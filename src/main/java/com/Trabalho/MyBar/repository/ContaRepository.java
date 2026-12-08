package com.Trabalho.MyBar.repository;

import java.time.LocalDate;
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
				OR c.cliente_cpf.cpf = :cpf)
			AND (:nomeCliente IS NULL
				OR LOWER(c.cliente_cpf.nome) LIKE LOWER(CONCAT('%', :nomeCliente, '%')))
			ORDER BY c.data_abertura DESC, c.hora_abertura DESC, c.numero ASC
			""")
	List<Conta> filtrarContas(
			@Param("ativo") Boolean ativo,
			@Param("numero") Integer numero,
			@Param("cpf") String cpf,
			@Param("nomeCliente") String nomeCliente
	);

	@Query("SELECT COUNT(c) FROM Conta c " +
           "WHERE c.ativo = false AND c.data_abertura BETWEEN :inicio AND :fim")
    long contarContasFechadas(@Param("inicio") LocalDate inicio,
                              @Param("fim") LocalDate fim);
}
