package br.com.fiap3espa.auto_escola_3espa.controller;

import br.com.fiap3espa.auto_escola_3espa.instrutor.DadosCadastroInstrutor;
import br.com.fiap3espa.auto_escola_3espa.instrutor.DadosListagemInstrutor;
import br.com.fiap3espa.auto_escola_3espa.instrutor.Instrutor;
import br.com.fiap3espa.auto_escola_3espa.instrutor.InstrutorRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/instrutores")
public class InstrutorController {

    @Autowired
    private InstrutorRepository repository;

    @PostMapping
    @Transactional
    public void cadastrarInstrutor(@RequestBody @Valid DadosCadastroInstrutor dados) {
        //System.out.println(dados);
        repository.save(new Instrutor(dados));
    }

    @GetMapping
    public Page<DadosListagemInstrutor> listarInstrutores(Pageable paginacao){
        return repository.findAll(paginacao).map(DadosListagemInstrutor::new);
    }

    @PutMapping
    public void atualizarInstrutor() {

    }

    @DeleteMapping
    public void excluirInstrutor() {

    }
}