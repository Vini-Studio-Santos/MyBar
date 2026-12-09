package com.Trabalho.MyBar.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.Trabalho.MyBar.dto.ExclusaoAutorizadaDTO;
import com.Trabalho.MyBar.dto.PagamentoRequestDTO;
import com.Trabalho.MyBar.service.FechamentoContaService;

@RestController
@CrossOrigin("*")
@RequestMapping("/contas/{contaId}/fechamento")
public class FechamentoContaController {

    @Autowired
    private FechamentoContaService fechamentoContaService;

    @GetMapping
    public ResponseEntity<?> obterResumo(@PathVariable Integer contaId) {
        try {
            return ResponseEntity.ok(fechamentoContaService.obterResumoFechamento(contaId));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PostMapping("/pagamentos")
    public ResponseEntity<?> registrarPagamento(@PathVariable Integer contaId, @RequestBody PagamentoRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(fechamentoContaService.registrarPagamento(contaId, dto));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @DeleteMapping("/pagamentos/{pagamentoId}")
    public ResponseEntity<?> excluirPagamento(
            @PathVariable Integer contaId,
            @PathVariable Integer pagamentoId,
            @RequestBody ExclusaoAutorizadaDTO authAdmin) {
        try {
            return ResponseEntity.ok(fechamentoContaService.excluirPagamento(contaId, pagamentoId, authAdmin));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PostMapping("/concluir")
    public ResponseEntity<?> concluirFechamento(@PathVariable Integer contaId) {
        try {
            return ResponseEntity.ok(fechamentoContaService.concluirFechamento(contaId));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }
}