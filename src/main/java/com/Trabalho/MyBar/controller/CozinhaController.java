package com.Trabalho.MyBar.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.Trabalho.MyBar.service.CozinhaService;

@RestController
@CrossOrigin("*")
@RequestMapping("/cozinha")
public class CozinhaController {

    @Autowired
    private CozinhaService cozinhaService;

    @GetMapping
    public ResponseEntity<?> pesquisar(
            @RequestParam(required = false) Integer numeroConta,
            @RequestParam(required = false) String status) {
        try {
            return ResponseEntity.ok(cozinhaService.pesquisarPedidos(numeroConta, status));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PutMapping("/{itemContaId}/receber")
    public ResponseEntity<?> receber(@PathVariable Integer itemContaId) {
        try {
            return ResponseEntity.ok(cozinhaService.receberPedido(itemContaId));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PutMapping("/{itemContaId}/entregar")
    public ResponseEntity<?> entregar(@PathVariable Integer itemContaId) {
        try {
            return ResponseEntity.ok(cozinhaService.entregarPedido(itemContaId));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }
}