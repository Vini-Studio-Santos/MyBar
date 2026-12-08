package com.Trabalho.MyBar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Trabalho.MyBar.model.Conta;
import com.Trabalho.MyBar.repository.ContaRepository;

@Service
public class ContaService {

	@Autowired
	private ContaRepository contaRepository;
	
	public List<Conta> pesquisarConta(Integer numero, String cpf, String nomeCliente, Boolean ativo){
		List<Conta> lista = contaRepository.filtrarContas(ativo=ativo,numero=numero , cpf=cpf, nomeCliente=nomeCliente);
		return lista;
	}
}
