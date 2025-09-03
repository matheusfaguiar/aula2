package com.matheusaguiar.aula2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

import com.matheusaguiar.aula2.model.Pessoa;

@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, UUID> {
}