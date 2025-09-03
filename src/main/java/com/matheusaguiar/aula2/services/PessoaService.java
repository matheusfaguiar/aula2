package com.matheusaguiar.aula2.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.matheusaguiar.aula2.model.Pessoa;
import com.matheusaguiar.aula2.repository.PessoaRepository;

@Service
public class PessoaService{

    @Autowired
    private PessoaRepository pessoaRepository;
    
    public List<Pessoa> findByNome(String nome){
        List<Pessoa> pessoas = pessoaRepository.findAll();
        pessoas.removeIf(p -> !p.getNome().toLowerCase().contains(nome.toLowerCase()));
        return pessoas;
    }

    public List<Pessoa> findByIdadeGreaterThan(int idade){
        List<Pessoa> pessoas = pessoaRepository.findAll();
        pessoas.removeIf(p -> !(p.getIdade() > idade));
        return pessoas;
    }
}
