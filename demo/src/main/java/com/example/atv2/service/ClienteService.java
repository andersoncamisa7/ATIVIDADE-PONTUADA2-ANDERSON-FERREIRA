package com.example.atv2.service;

import com.example.atv2.exception.EntidadeDuplicadaException;
import com.example.atv2.model.Cliente;
import com.example.atv2.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public Cliente salvar(Cliente c) {
        if (repository.existsByEmail(c.getEmail())) {
            throw new EntidadeDuplicadaException("Cliente já cadastrado.");
        }
        return repository.save(c);
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado."));
    }

    public Cliente atualizar(Long id, Cliente novosDados) {
        Cliente existente = buscarPorId(id);
        if (repository.existsByEmailAndIdNot(novosDados.getEmail(), id)) {
            throw new EntidadeDuplicadaException("E-mail já cadastrado em outro cliente.");
        }
        existente.setNome(novosDados.getNome());
        existente.setCpf(novosDados.getCpf());
        existente.setDataNascimento(novosDados.getDataNascimento());
        existente.setEmail(novosDados.getEmail());
        existente.setSenha(novosDados.getSenha()); // Aspecto de segurança: ideal seria criptografar
        return repository.save(existente);
    }

    public void deletar(Long id) {
        Cliente c = buscarPorId(id);
        repository.delete(c);
    }
}