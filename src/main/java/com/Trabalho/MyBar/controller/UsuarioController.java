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

import com.Trabalho.MyBar.model.Usuario;
import com.Trabalho.MyBar.service.UsuarioService;

@RestController 
@CrossOrigin ("*")
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired 
    private UsuarioService usuarioService;

    @GetMapping 
    public ResponseEntity<List<Usuario>> pesquisar(@RequestParam(required = false) String nome){
        return ResponseEntity.status(200).body(usuarioService.pesquisaUsuarios(nome));
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Usuario> visualizar(@PathVariable Integer codigo){
        return ResponseEntity.status(200).body(usuarioService.buscarUsuario(codigo));
    }

    @PostMapping 
    public ResponseEntity<Usuario> criar(@RequestBody Usuario usuario){
        return ResponseEntity.status(201).body(usuarioService.criarUsuario(usuario));
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<Usuario> editar(@PathVariable Integer codigo, @RequestBody Usuario dados) {
        return ResponseEntity.status(200).body(usuarioService.editarUsuario(codigo, dados));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> excluir(@PathVariable Integer codigo) {
        usuarioService.excluirUsuario(codigo);
        return ResponseEntity.noContent().build();
    }
}
