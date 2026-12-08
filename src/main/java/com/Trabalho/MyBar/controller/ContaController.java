package com.Trabalho.MyBar.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Trabalho.MyBar.model.Conta;
import com.Trabalho.MyBar.model.Usuario;
import com.Trabalho.MyBar.service.ContaService;

@RestController
@CrossOrigin("*")
@RequestMapping("/contas")
public class ContaController {

	@Autowired
	private ContaService contaService;
	
	@GetMapping
	public ResponseEntity<List<Conta>> pesquisarContas (@RequestParam(defaultValue = "0") int id, @RequestParam(defaultValue = "0") int cpf, 
	                                                    @RequestParam(defaultValue = "") String nome, @RequestParam boolean ativo) {
		return ResponseEntity.status(200).body(contaService.pesquisarContas(id, cpf, nome, ativo));
	}
	
	@PostMapping
	public ResponseEntity<Conta> criarConta (@RequestBody Conta conta, @RequestBody Usuario usuario){
		return ResponseEntity.status(201).body(contaService.abrirConta(conta, usuario));
	}
	
}
