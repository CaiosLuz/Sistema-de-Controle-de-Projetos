package com.example.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.entity.Projeto;

@Repository
public interface ProjetoRepository extends JpaRepository<Projeto, Integer> {

    @Query("SELECT p FROM Projeto p LEFT JOIN FETCH p.funcionarios WHERE p.id = :id")
    Optional<Projeto> findByIdFetchFuncionarios(@Param("id") Integer id);

    // Adicione esta linha para o método buscarProjetosPorPeriodo do Service funcionar
    List<Projeto> findByDataInicioBetween(java.time.LocalDate inicio, java.time.LocalDate fim);
}