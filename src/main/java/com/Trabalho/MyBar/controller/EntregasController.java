package com.Trabalho.MyBar.controller;

import java.util.Map;
import java.util.NoSuchElementException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.Trabalho.MyBar.dto.RegistrarEntregaRequestDTO;
import com.Trabalho.MyBar.model.Usuario;
import com.Trabalho.MyBar.service.EntregasService;

@RestController
@CrossOrigin("*")
@RequestMapping("/entregas")
public class EntregasController {

    @Autowired
    private EntregasService entregasService;

    @GetMapping
    public ResponseEntity<?> pesquisar(
            @RequestParam(required = false) Integer numeroConta,
            @RequestParam(required = false) String cliente) {
        try {
            return ResponseEntity.ok(entregasService.pesquisarPedidos(numeroConta, cliente));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/garcom/{codigoGarcom}")
    public ResponseEntity<?> buscarGarcom(@PathVariable Integer codigoGarcom) {
        try {
            Usuario garcom = entregasService.buscarGarcomPorCodigo(codigoGarcom);
            return ResponseEntity.ok(Map.of("codigo", garcom.getCodigo(), "nome", garcom.getNome()));
        } catch (IllegalArgumentException | NoSuchElementException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PutMapping("/{itemContaId}/receber")
    public ResponseEntity<?> receber(@PathVariable Integer itemContaId) {
        try {
            return ResponseEntity.ok(entregasService.receberPedidoBar(itemContaId));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PutMapping("/{itemContaId}/entregar")
    public ResponseEntity<?> registrarEntrega(
            @PathVariable Integer itemContaId,
            @RequestBody RegistrarEntregaRequestDTO dto) {
        try {
            return ResponseEntity.ok(entregasService.registrarEntrega(itemContaId, dto));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }
}