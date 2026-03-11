package com.fatec.cadastroDois.controle.correntista;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.cadastroDois.modelo.dto.CorrentistaDTO;
import com.fatec.cadastroDois.modelo.entidade.Correntista;
import com.fatec.cadastroDois.servico.Cadastrador;

import jakarta.validation.Valid;

@RestController
public class ControleCadastro {
    @Autowired
    private Cadastrador servico;

    @PostMapping("/cadastrar")
    public ResponseEntity<String> cadastrar(@RequestBody @Valid CorrentistaDTO correntistaDTO){
        
        Correntista correntista = new Correntista();
        correntista.setNome(correntistaDTO.getNome());

        this.servico.cadastrar(correntista);
    
        return new ResponseEntity<>("Correntista criado com sucesso", HttpStatus.CREATED);
        
    }
}
