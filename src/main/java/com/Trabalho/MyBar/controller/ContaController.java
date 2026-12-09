package com.Trabalho.MyBar.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.Trabalho.MyBar.dto.ContaRequestDTO;
import com.Trabalho.MyBar.dto.ContaResponseDTO;
import com.Trabalho.MyBar.service.ContaService;

@RestController
@CrossOrigin("*")
@RequestMapping("/contas")
public class ContaController {

    @Autowired
    private ContaService contaService;

    @GetMapping
    public ResponseEntity<List<ContaResponseDTO>> pesquisar(
            @RequestParam(required = false) Integer numero,
            @RequestParam(required = false) String cpf,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Boolean aberta) {
        return ResponseEntity.ok(contaService.pesquisar(numero, cpf, nome, aberta));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> visualizar(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(contaService.buscarPorId(id));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PostMapping
    public ResponseEntity<?> abrirConta(@RequestBody ContaRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(contaService.abrirConta(dto));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> alterarConta(@PathVariable Integer id, @RequestBody ContaRequestDTO dto) {
        try {
            return ResponseEntity.ok(contaService.alterarConta(id, dto));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluirConta(@PathVariable Integer id) {
        try {
            contaService.excluirConta(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }
}