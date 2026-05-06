package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dto.DadosSetorDTO;
import com.example.dto.SetorDTO;
import com.example.entity.Funcionario;
import com.example.entity.Setor;
import com.example.repository.SetorRepository;

@Service
public class SetorService {

    @Autowired
    private SetorRepository setorRepository;

    public void adicionar(SetorDTO dto) {

        if (dto.getNome() == null || dto.getNome().isBlank()) {
            throw new RuntimeException("Nome obrigatório");
        }

        Setor setor = new Setor();

        setor.setNome(dto.getNome());

        setorRepository.save(setor);
    }

    public DadosSetorDTO buscarPorId(Integer id) {

        Setor setor = setorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Setor não encontrado"));

        DadosSetorDTO dto = new DadosSetorDTO();

        dto.setId(setor.getId());
        dto.setNome(setor.getNome());

        dto.setFuncionarios(
                setor.getFuncionarios()
                        .stream()
                        .map(Funcionario::getNome)
                        .toList()
        );

        return dto;
    }

    public List<Setor> listarComFuncionarios() {
        return setorRepository.findAllWithFuncionarios();
    }
}

