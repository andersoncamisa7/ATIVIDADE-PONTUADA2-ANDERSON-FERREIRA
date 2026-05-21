package com.example.atv2.controller;

import com.example.atv2.dto.FornecedorResponseDTO;
import com.example.atv2.model.Fornecedor;
import com.example.atv2.service.FornecedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {

    @Autowired
    private FornecedorService service;

    @PostMapping
    public ResponseEntity<SucessoResponse> criar(@RequestBody Fornecedor fornecedor) {
        service.salvar(fornecedor);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new SucessoResponse("Cadastrado com sucesso."));
    }

    @GetMapping
    public ResponseEntity<List<FornecedorResponseDTO>> listar() {
        List<FornecedorResponseDTO> dtos = service.listarTodos().stream()
                .map(FornecedorResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FornecedorResponseDTO> buscar(@PathVariable Long id) {
        Fornecedor f = service.buscarPorId(id);
        return ResponseEntity.ok(new FornecedorResponseDTO(f));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucessoResponse> atualizar(@PathVariable Long id, @RequestBody Fornecedor f) {
        service.atualizar(id, f);
        return ResponseEntity.ok(new SucessoResponse("Atualizado com sucesso."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SucessoResponse> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.ok(new SucessoResponse("Excluído com sucesso."));
    }
}