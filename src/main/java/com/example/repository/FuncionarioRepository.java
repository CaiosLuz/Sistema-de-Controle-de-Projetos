package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.entity.Funcionario;
import com.example.entity.Projeto;


@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {
    // Item C: Projetos vinculados a um funcionário
    @Query("SELECT p FROM Projeto p JOIN p.funcionarios f WHERE f.id = :id")
    List<Projeto> findProjetosByFuncionarioId(@Param("id") Integer id);

    List<Projeto> findProjetosById(Integer id);
}