package com.Trabalho.MyBar.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Trabalho.MyBar.model.ItemDeCardapio;
import com.Trabalho.MyBar.service.ItemDeCardapioService;

@RestController 
@CrossOrigin ("*")
@RequestMapping ("/itens-cardapio")
public class ItemDeCardapioController {

    @Autowired
	private ItemDeCardapioService itemDeCardapioService;

    @GetMapping 
    public ResponseEntity<List<ItemDeCardapio>> pesquisar( @RequestParam(required = false) Integer codigo,
                                                           @RequestParam(required = false) String descricao,
                                                           @RequestParam(required = false) Integer tipo){
        return ResponseEntity.status(200).body(itemDeCardapioService.pesquisarItemDeCardapio(codigo, descricao, tipo));
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<ItemDeCardapio> visualizar(@PathVariable Integer codigo){
        return ResponseEntity.status(200).body(itemDeCardapioService.buscarItemDeCardapio(codigo));
    }

    @PostMapping
    public ResponseEntity<ItemDeCardapio> criar(@RequestBody ItemDeCardapio item) {
        return ResponseEntity.status(201).body(itemDeCardapioService.criarItemDeCardapio(item));
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<ItemDeCardapio> editar(@PathVariable Integer codigo, @RequestBody ItemDeCardapio dados) {
        return ResponseEntity.status(200).body(itemDeCardapioService.editarItemDeCardapio(codigo, dados));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> excluir(@PathVariable Integer codigo) {
        itemDeCardapioService.excluirItemDeCardapio(codigo);
        return ResponseEntity.noContent().build();
    }
}
