package com.example.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dto.DadosProjetoDTO;
import com.example.dto.ProjetoDTO;
import com.example.entity.Funcionario;
import com.example.entity.Projeto;
import com.example.repository.FuncionarioRepository;
import com.example.repository.ProjetoRepository;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository projetoRepository;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    public void adicionar(ProjetoDTO dto) {

        if (dto.getDescricao() == null || dto.getDescricao().isBlank()) {
            throw new RuntimeException("Descrição obrigatória");
    }

        if (dto.getDataFim().isBefore(dto.getDataInicio())) {
            throw new RuntimeException("Data fim inválida");
    }

        Projeto projeto = new Projeto();

        projeto.setDescricao(dto.getDescricao());
        projeto.setDataInicio(dto.getDataInicio());
        projeto.setDataFim(dto.getDataFim());

        projetoRepository.save(projeto);
    }

    public DadosProjetoDTO buscarProjetoPorId(Integer id) {

        Projeto projeto = projetoRepository.findByIdFetchFuncionarios(id)
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));

        DadosProjetoDTO dto = new DadosProjetoDTO();

        dto.setId(projeto.getId());
        dto.setDescricao(projeto.getDescricao());
        dto.setDataInicio(projeto.getDataInicio());
        dto.setDataFim(projeto.getDataFim());

        dto.setFuncionarios(
                projeto.getFuncionarios()
                        .stream()
                        .map(Funcionario::getNome)
                        .toList()
        );

        return dto;
    }

    public void vincularFuncionario(Integer idProjeto, Integer idFuncionario) {

        Projeto projeto = projetoRepository.findById(idProjeto)
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));

        Funcionario funcionario = funcionarioRepository.findById(idFuncionario)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));

        if (projeto.getFuncionarios().contains(funcionario)) {
            throw new RuntimeException("Funcionário já vinculado");
        }

        projeto.getFuncionarios().add(funcionario);

        projetoRepository.save(projeto);
    }

    public List<Projeto> buscarProjetosPorPeriodo(LocalDate inicio, LocalDate fim) {

        return projetoRepository.findByDataInicioBetween(inicio, fim);
    }
}