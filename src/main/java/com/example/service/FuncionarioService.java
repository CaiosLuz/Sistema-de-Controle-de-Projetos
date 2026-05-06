package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dto.FuncionarioDTO;
import com.example.entity.Funcionario;
import com.example.entity.Projeto;
import com.example.entity.Setor;
import com.example.repository.FuncionarioRepository;
import com.example.repository.SetorRepository;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Autowired
    private SetorRepository setorRepository;

        public void adicionar(FuncionarioDTO dto) {

        if (dto.getNome() == null || dto.getNome().isBlank()) {
            throw new RuntimeException("Nome obrigatório");
        }

        Setor setor = setorRepository.findById(dto.getSetorId())
                .orElseThrow(() -> new RuntimeException("Setor não encontrado"));

        Funcionario funcionario = new Funcionario();

        funcionario.setNome(dto.getNome());
        funcionario.setSetor(setor);

        funcionarioRepository.save(funcionario);
    }

    public List<Projeto> buscarProjetos(Integer idFuncionario) {
        return funcionarioRepository.findProjetosById(idFuncionario);
    }
}