package com.Trabalho.MyBar.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.Trabalho.MyBar.dto.ExclusaoAutorizadaDTO;
import com.Trabalho.MyBar.dto.LancarItemRequestDTO;
import com.Trabalho.MyBar.service.ItemContaService;

@RestController
@CrossOrigin("*")
@RequestMapping("/contas/{contaId}/itens")
public class ItemContaController {

    @Autowired
    private ItemContaService itemContaService;

    @GetMapping
    public ResponseEntity<?> listarItens(@PathVariable Integer contaId) {
        try {
            return ResponseEntity.ok(itemContaService.listarItensAtivosDaConta(contaId));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PostMapping
    public ResponseEntity<?> lancarItem(@PathVariable Integer contaId, @RequestBody LancarItemRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(itemContaService.lancarItem(contaId, dto));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PostMapping("/lote")
    public ResponseEntity<?> lancarItensEmLote(@PathVariable Integer contaId, @RequestBody List<LancarItemRequestDTO> itens) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(itemContaService.lancarItensEmLote(contaId, itens));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @DeleteMapping("/{itemContaId}")
    public ResponseEntity<?> excluirItem(
            @PathVariable Integer contaId,
            @PathVariable Integer itemContaId,
            @RequestBody ExclusaoAutorizadaDTO authAdmin) {
        try {
            itemContaService.excluirItem(contaId, itemContaId, authAdmin);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }
}