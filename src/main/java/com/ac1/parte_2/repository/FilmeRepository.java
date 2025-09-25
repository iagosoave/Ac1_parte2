package com.ac1.parte_2.repository;

import com.ac1.parte_2.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FilmeRepository extends JpaRepository<Filme, Long> {
    
    
    List<Filme> findByDuracaoGreaterThan(Integer duracao);
    
   
    List<Filme> findByDuracaoLessThanEqual(Integer duracao);
    
    
    List<Filme> findByTituloStartingWithIgnoreCase(String titulo);
}