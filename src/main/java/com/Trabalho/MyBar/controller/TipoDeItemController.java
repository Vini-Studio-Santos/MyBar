package com.Trabalho.MyBar.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Trabalho.MyBar.model.TipoDeItem;
import com.Trabalho.MyBar.service.TipoDeItemService;

@RestController
@CrossOrigin("*")
@RequestMapping("/tipos-itens")
public class TipoDeItemController {

    @Autowired
    private TipoDeItemService tipoDeItemService;

    @GetMapping
    public ResponseEntity<List<TipoDeItem>> pesquisar(@RequestParam(required = false) String descricao) {
        return ResponseEntity.status(200).body(tipoDeItemService.pesquisarTipoDeItem(descricao));
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<TipoDeItem> visualizar(@PathVariable Integer codigo) {
        return ResponseEntity.status(200).body(tipoDeItemService.buscarTipoDeItem(codigo));
    }

    @PostMapping
    public ResponseEntity<TipoDeItem> criar(@RequestBody TipoDeItem tipo) {
        return ResponseEntity.status(201).body(tipoDeItemService.criarTipoDeItem(tipo));
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<TipoDeItem> editar(@PathVariable Integer codigo, @RequestBody TipoDeItem dados) {
        return ResponseEntity.status(200).body(tipoDeItemService.editarTipoDeItem(codigo, dados));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> excluir(@PathVariable Integer codigo) {
        tipoDeItemService.excluirTipoDeItem(codigo);
        return ResponseEntity.noContent().build();
    }
}
