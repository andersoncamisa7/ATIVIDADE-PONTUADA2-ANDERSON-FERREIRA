package com.example.atv2.controller;

import com.example.atv2.dto.ClienteResponseDTO;
import com.example.atv2.model.Cliente;
import com.example.atv2.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @PostMapping
    public ResponseEntity<SucessoResponse> criar(@RequestBody Cliente cliente) {
        service.salvar(cliente);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new SucessoResponse("Cadastrado com sucesso."));
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listar() {
        List<ClienteResponseDTO> dtos = service.listarTodos().stream()
                .map(ClienteResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> buscar(@PathVariable Long id) {
        Cliente c = service.buscarPorId(id);
        return ResponseEntity.ok(new ClienteResponseDTO(c));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucessoResponse> atualizar(@PathVariable Long id, @RequestBody Cliente c) {
        service.atualizar(id, c);
        return ResponseEntity.ok(new SucessoResponse("Atualizado com sucesso."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SucessoResponse> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.ok(new SucessoResponse("Excluído com sucesso."));
    }
}