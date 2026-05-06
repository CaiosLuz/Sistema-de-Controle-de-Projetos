package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.DadosSetorDTO;
import com.example.dto.SetorDTO;
import com.example.entity.Setor;
import com.example.service.SetorService;

@RestController
@RequestMapping("/setores")
public class SetorController {

    @Autowired
    private SetorService setorService;

    @PostMapping
    public void adicionar(@RequestBody SetorDTO setor) {

        setorService.adicionar(setor);
    }

    @GetMapping("/{id}")
    public DadosSetorDTO buscarSetorPorId(@PathVariable Integer id) {

        return setorService.buscarPorId(id);
    }

    @GetMapping
    public List<Setor> listarComFuncionarios() {

        return setorService.listarComFuncionarios();
    }
}