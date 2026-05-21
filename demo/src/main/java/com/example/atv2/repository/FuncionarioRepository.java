package com.example.atv2.repository;

import com.example.atv2.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
    // Verifica se já existe um funcionário com este e-mail (usado no Cadastro)
    boolean existsByEmail(String email);
    
    // Verifica se o e-mail já existe em OUTRO funcionário (usado na Atualização)
    boolean existsByEmailAndIdNot(String email, Long id);
}