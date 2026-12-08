package com.Trabalho.MyBar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Trabalho.MyBar.model.Conta;

public interface ContaRepository extends JpaRepository<Conta, Integer>{

	@Query("""
		    SELECT c FROM Conta c
		    JOIN FETCH c.cliente cli
		    WHERE (:cpf IS NULL OR cli.cpf = :cpf)
		    AND (:nome IS NULL OR LOWER(cli.nome) LIKE LOWER(CONCAT('%', :nome, '%')))
		    AND (:id IS NULL OR c.id = :id)
		    AND (:ativo IS NULL OR c.ativo = :ativo)
		    ORDER BY cli.nome ASC
		""")
		List<Conta> filtrarContas(
		    @Param("cpf") int cpf,
		    @Param("nome") String nome,
		    @Param("id") int id,
		    @Param("ativo") Boolean ativo
		);

	@Query("SELECT COUNT(c) > 0 FROM Conta c WHERE c.numero = :numero AND c.ativo = true")
	boolean existeContaAbertaComNumero(@Param("numero") Integer numero);
	
}
