package com.fatec.cadastroDois.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.cadastroDois.modelo.entidade.Correntista;
import com.fatec.cadastroDois.repositorio.Correntistas;

@Service
public class Cadastrador {
    @Autowired
    private Correntistas repositorio;

    public void cadastrar(Correntista correntista) {
        this.repositorio.save(correntista);
    }
}
