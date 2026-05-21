package com.example.atv2.controller;

import com.example.atv2.dto.FuncionarioResponseDTO;
import com.example.atv2.model.Funcionario;
import com.example.atv2.service.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    @PostMapping
    public ResponseEntity<SucessoResponse> criar(@RequestBody Funcionario funcionario) {
        service.salvar(funcionario);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new SucessoResponse("Cadastrado com sucesso."));
    }

    @GetMapping
    public ResponseEntity<List<FuncionarioResponseDTO>> listar() {
        List<FuncionarioResponseDTO> dtos = service.listarTodos().stream()
                .map(FuncionarioResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> buscar(@PathVariable Long id) {
        Funcionario f = service.buscarPorId(id);
        return ResponseEntity.ok(new FuncionarioResponseDTO(f));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucessoResponse> atualizar(@PathVariable Long id, @RequestBody Funcionario f) {
        service.atualizar(id, f);
        return ResponseEntity.ok(new SucessoResponse("Atualizado com sucesso."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SucessoResponse> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.ok(new SucessoResponse("Excluído com sucesso."));
    }
}