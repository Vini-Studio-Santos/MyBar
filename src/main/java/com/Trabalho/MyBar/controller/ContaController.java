package com.Trabalho.MyBar.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Trabalho.MyBar.model.Conta;
import com.Trabalho.MyBar.service.ContaService;

@RestController 
@CrossOrigin ("*")
@RequestMapping ("/contas")
public class ContaController {

	@Autowired
	private ContaService contaService;
	
	@GetMapping 
    public ResponseEntity<List<Conta>> pesquisar( @RequestParam(required = false) Integer numero,
                                                           @RequestParam(required = false) String cpf,
                                                           @RequestParam(required = false) String nomeCliente,
                                                           @RequestParam(required = false) Boolean ativo){
        return ResponseEntity.status(200).body(contaService.pesquisarConta(numero, cpf, nomeCliente, ativo));
    }
}
