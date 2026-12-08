package com.Trabalho.MyBar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Trabalho.MyBar.model.Conta;
import com.Trabalho.MyBar.model.Usuario;
import com.Trabalho.MyBar.repository.ContaRepository;

@Service
public class ContaService {
	
	@Autowired
	private ContaRepository contaRepository;
	
	@Autowired
	private UsuarioService usuarioService;
	
	public Conta abrirConta (Conta conta, Usuario usuario) {
		if (usuarioService.verificarCredenciais(usuario, "garcom") && !(contaRepository.existeContaAbertaComNumero(conta.getNumero()))) {
			Conta contaNova = contaRepository.save(conta);		
			return contaNova;
		} else {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Acesso negado");
		}
	}
	
	public void excluirConta (int codigo) {
		contaRepository.deleteById(codigo);
	}
	
	public List<Conta> pesquisarContas(int id, int cpf, String nome, boolean ativo) {
		List<Conta> lista = contaRepository.filtrarContas(cpf, nome, id, ativo);
		return lista;
	}

}
