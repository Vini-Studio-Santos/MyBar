package com.Trabalho.MyBar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Trabalho.MyBar.model.Usuario;
import com.Trabalho.MyBar.repository.UsuarioRepository;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository repository;
	
	public boolean verificarCredenciais(Usuario usuario, String tipoAutorizado) {
		Usuario usuarioCorrespondente = repository.findById(usuario.getCodigo()).orElseThrow(() -> 
										new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado"));
		if (usuario.getSenha() == usuarioCorrespondente.getSenha() && usuarioCorrespondente.getTipo() == tipoAutorizado)
			return true;
		else
			return false;
	}
}
