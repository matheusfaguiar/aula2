package com.matheusaguiar.aula2.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.matheusaguiar.aula2.model.Pessoa;
import com.matheusaguiar.aula2.repository.PessoaRepository;
import com.matheusaguiar.aula2.services.PessoaService;

@RestController
public class HelloController {
    @Autowired
    PessoaRepository pessoaRepository;

    @Autowired
    PessoaService pessoaService;

    @GetMapping("")
    public String helloWorld() {
        return "Hello, World!";
    }

    @GetMapping("/{nome}")
    public String boasVindas(@PathVariable String nome) {
        return "Boas vindas, " + nome + "!";
    }
    

    @GetMapping("/pessoas")
    public ResponseEntity<?> listarPessoas() {
        List<Pessoa> pessoas = pessoaRepository.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(pessoas);
    }

    @GetMapping("/pessoas/nome/{nome}")
    public ResponseEntity<?> listarPessoasPorNome(@PathVariable String nome) {
        List<Pessoa> pessoas = pessoaService.findByNome(nome);
        return ResponseEntity.status(HttpStatus.OK).body(pessoas);
    }


    @GetMapping("/pessoas/idade/{idade}")
    public ResponseEntity<?> listarPessoasPorIdade(@PathVariable int idade) {
        List<Pessoa> pessoas = pessoaService.findByIdadeGreaterThan(idade);
        return ResponseEntity.status(HttpStatus.OK).body(pessoas);
    }

    @GetMapping("/pessoas/{id}")
    public ResponseEntity<?> getPessoa(@PathVariable UUID id) {
        Pessoa pessoa = pessoaRepository.findById(id).orElse(null);
        return ResponseEntity.status(HttpStatus.OK).body(pessoa);
    }

    @PostMapping("/pessoas")
    public ResponseEntity<Pessoa> addPessoas(@RequestBody Pessoa pessoa) {
        Pessoa nova = pessoaRepository.save(pessoa);
        return ResponseEntity.status(HttpStatus.CREATED).body(nova);
    }

    @PutMapping("/pessoas")
    public ResponseEntity<Pessoa> updatePessoas(@RequestBody Pessoa pessoa) {
        UUID id = pessoa.getId();
        Pessoa existente = pessoaRepository.findById(id).orElse(null);
        if (existente != null) {
            pessoaRepository.save(pessoa);
            return ResponseEntity.status(HttpStatus.OK).build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/pessoas/{id}")
    public ResponseEntity<Pessoa> deletePessoas(@PathVariable UUID id) {
        try{
            pessoaRepository.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).build();
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}