package com.fatec.cadastroDois.controle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.fatec.cadastroDois.modelo.Correntista;
import com.fatec.cadastroDois.servico.Cadastrador;

@RestController
public class ControleCadastro {
    @Autowired
    private Cadastrador servico;

    @PostMapping("/cadastrar")
    public ResponseEntity<String> cadastrar(@RequestBody Correntista correntista){
        this.servico.cadastrar(correntista);
    
        return new ResponseEntity<>("Correntista criado com sucesso", HttpStatus.CREATED);
        
    }
}
