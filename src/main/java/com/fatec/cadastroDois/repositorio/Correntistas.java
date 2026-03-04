package com.fatec.cadastroDois.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fatec.cadastroDois.modelo.Correntista;

public interface Correntistas extends JpaRepository<Correntista, Long> {}
