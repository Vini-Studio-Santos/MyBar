package com.Trabalho.MyBar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Trabalho.MyBar.model.Conta;

public interface ContaRepository extends JpaRepository<Conta, Integer>{

	@Query("""
			SELECT c
			FROM Conta c
			WHERE (:ativo IS NULL OR c.ativo = :ativo)
			AND (:numero IS NULL OR c.numero = :numero)
			AND (:cpf IS NULL
				OR TRIM(:cpf) = ''
				OR c.cliente_cpf.cpf = TRIM(:cpf))
			AND (:nomeCliente IS NULL
				OR TRIM(:nomeCliente) = ''
				OR LOWER(c.cliente_cpf.nome) LIKE LOWER(CONCAT('%', TRIM(:nomeCliente), '%')))
			ORDER BY c.dataAbertura DESC, c.horaAbertura DESC, c.numero ASC
			""")
	List<Conta> filtrarContas(
			@Param("ativo") Boolean ativo,
			@Param("numero") Integer numero,
			@Param("cpf") String cpf,
			@Param("nomeCliente") String nomeCliente
	);
}
