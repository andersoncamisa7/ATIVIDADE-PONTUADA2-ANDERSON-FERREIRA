package com.example.atv2.dto;

import com.example.atv2.model.Fornecedor;
import lombok.Data;

@Data
public class FornecedorResponseDTO {
    private String nome;
    private String email;
    private String telefone;

    public FornecedorResponseDTO(Fornecedor fornecedor) {
        this.nome = fornecedor.getNome();
        this.email = fornecedor.getEmail();
        this.telefone = fornecedor.getTelefone();
    }
}