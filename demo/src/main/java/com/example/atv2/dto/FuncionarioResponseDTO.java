package com.example.atv2.dto;

import com.example.atv2.model.Funcionario;
import lombok.Data;

@Data
public class FuncionarioResponseDTO {
    private String nome;
    private String email;
    private String telefone;
    private String setor;
    private double salario;

    // Construtor que transforma o Model em DTO automaticamente
    public FuncionarioResponseDTO(Funcionario funcionario) {
        this.nome = funcionario.getNome();
        this.email = funcionario.getEmail();
        this.telefone = funcionario.getTelefone(); // usando o get do atributo mapeado
        this.setor = funcionario.getSetor();
        this.salario = funcionario.getSalario();
    }
}