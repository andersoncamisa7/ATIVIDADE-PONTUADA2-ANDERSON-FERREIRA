package com.example.atv2.dto;

import com.example.atv2.model.Cliente;
import lombok.Data;

@Data
public class ClienteResponseDTO {
    private String nome;
    private String dataNascimento;
    private String email;

    public ClienteResponseDTO(Cliente cliente) {
        this.nome = cliente.getNome();
        this.dataNascimento = cliente.getDataNascimento();
        this.email = cliente.getEmail();
    }
}