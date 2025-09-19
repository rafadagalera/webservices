package br.com.fiap3espa.Auto_Escola_3ESPA.controller;

import br.com.fiap3espa.Auto_Escola_3ESPA.instrutor.DadosCadastroInstrutor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instrutores")
public class InstrutorController {
    @PostMapping
    public void cadastrarInstrutor(@RequestBody DadosCadastroInstrutor dados){
        System.out.println(dados);
    }
}
