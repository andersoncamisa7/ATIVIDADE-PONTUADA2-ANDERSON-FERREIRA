package com.example.atv2.service;

import com.example.atv2.exception.EntidadeDuplicadaException;
import com.example.atv2.model.Fornecedor;
import com.example.atv2.repository.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FornecedorService {

    @Autowired
    private FornecedorRepository repository;

    public Fornecedor salvar(Fornecedor f) {
        if (repository.existsByEmail(f.getEmail())) {
            throw new EntidadeDuplicadaException("Fornecedor já cadastrado.");
        }
        return repository.save(f);
    }

    public List<Fornecedor> listarTodos() {
        return repository.findAll();
    }

    public Fornecedor buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado."));
    }

    public Fornecedor atualizar(Long id, Fornecedor novosDados) {
        Fornecedor existente = buscarPorId(id);
        if (repository.existsByEmailAndIdNot(novosDados.getEmail(), id)) {
            throw new EntidadeDuplicadaException("E-mail já cadastrado em outro fornecedor.");
        }
        existente.setNome(novosDados.getNome());
        existente.setCnpj(novosDados.getCnpj());
        existente.setEmail(novosDados.getEmail());
        existente.setTelefone(novosDados.getTelefone());
        return repository.save(existente);
    }

    public void deletar(Long id) {
        Fornecedor f = buscarPorId(id);
        repository.delete(f);
    }
}