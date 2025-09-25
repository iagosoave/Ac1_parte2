package com.ac1.parte_2.repository;

import com.ac1.parte_2.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DiretorRepository extends JpaRepository<Diretor, Long> {
    
    List<Diretor> findByNomeStartingWith(String nome);
    
    @Query("SELECT d FROM Diretor d LEFT JOIN FETCH d.filmes WHERE d.id = :id")
    Optional<Diretor> findByIdWithFilmes(@Param("id") Long id);
    
    @Query("SELECT d FROM Diretor d WHERE d.nome LIKE :nome%")
    List<Diretor> buscarDiretoresPorNomeComecandoCom(@Param("nome") String nome);
    
    @Query("SELECT DISTINCT d FROM Diretor d LEFT JOIN FETCH d.filmes")
    List<Diretor> findAllWithFilmes();
}