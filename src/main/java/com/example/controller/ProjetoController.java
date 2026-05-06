package com.example.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.DadosProjetoDTO;
import com.example.dto.ProjetoDTO;
import com.example.entity.Projeto;
import com.example.service.ProjetoService;

@RestController
@RequestMapping("/projetos")
@CrossOrigin(origins = "*")
public class ProjetoController {

    @Autowired
    private ProjetoService projetoService;

    @PostMapping
    public void adicionar(@RequestBody ProjetoDTO projeto) {

        projetoService.adicionar(projeto);
    }

    @GetMapping("/{id}")
    public DadosProjetoDTO buscarProjetoPorId(@PathVariable Integer id) {

        return projetoService.buscarProjetoPorId(id);
    }

    @PutMapping("/{idProjeto}/funcionario/{idFuncionario}")
    public void vincularFuncionario(
            @PathVariable Integer idProjeto,
            @PathVariable Integer idFuncionario) {

        projetoService.vincularFuncionario(idProjeto, idFuncionario);
    }

    @GetMapping("/periodo")
    public List<Projeto> buscarPorPeriodo(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fim) {

        return projetoService.buscarProjetosPorPeriodo(inicio, fim);
    }

    @Autowired
    private com.example.repository.ProjetoRepository projetoRepository; 

    @GetMapping
    public List<Projeto> listarTodos() {
        return projetoRepository.findAll();
    }
}
