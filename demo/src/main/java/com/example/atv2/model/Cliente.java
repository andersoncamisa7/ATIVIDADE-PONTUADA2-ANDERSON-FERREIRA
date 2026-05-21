package com.example.atv2.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "clientes")
@Data
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String cpf;
    
    // Como no diagrama está "DataNascimento", usamos a convenção camelCase do Java
    private String dataNascimento; 

    @Column(unique = true, nullable = false) // Impede e-mails duplicados para clientes
    private String email;

    private String senha;
}