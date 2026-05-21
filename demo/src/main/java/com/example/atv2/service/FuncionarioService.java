package com.example.atv2.service;

import com.example.atv2.exception.EntidadeDuplicadaException;
import com.example.atv2.model.Funcionario;
import com.example.atv2.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    public Funcionario salvar(Funcionario f) {
        if (repository.existsByEmail(f.getEmail())) {
            throw new EntidadeDuplicadaException("Funcionário já cadastrado.");
        }
        return repository.save(f);
    }

    public List<Funcionario> listarTodos() {
        return repository.findAll();
    }

    public Funcionario buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado."));
    }

    public Funcionario atualizar(Long id, Funcionario novosDados) {
        Funcionario existente = buscarPorId(id);
        if (repository.existsByEmailAndIdNot(novosDados.getEmail(), id)) {
            throw new EntidadeDuplicadaException("E-mail já cadastrado em outro funcionário.");
        }
        existente.setNome(novosDados.getNome());
        existente.setCpf(novosDados.getCpf());
        existente.setEmail(novosDados.getEmail());
        existente.setTelefone(novosDados.getTelefone());
        existente.setSetor(novosDados.getSetor());
        existente.setSalario(novosDados.getSalario());
        return repository.save(existente);
    }

    public void deletar(Long id) {
        Funcionario f = buscarPorId(id);
        repository.delete(f);
    }
}