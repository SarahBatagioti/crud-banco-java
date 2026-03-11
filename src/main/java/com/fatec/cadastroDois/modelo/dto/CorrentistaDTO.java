package com.fatec.cadastroDois.modelo.dto;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class CorrentistaDTO {
    private Long id;
    @NotBlank(message = "Nome do correntista não deve ser branco")
    private String nome;
}
