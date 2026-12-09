package com.Trabalho.MyBar.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Trabalho.MyBar.model.Pagamentos;

public interface PagamentosRepository extends JpaRepository<Pagamentos, Integer> {

    @Query("SELECT SUM(p.valor) FROM Pagamentos p " +
           "WHERE p.ativo = true AND p.conta_id.ativo = false " +
           "AND p.conta_id.data_abertura BETWEEN :inicio AND :fim")
    BigDecimal somarPagamentos(@Param("inicio") LocalDate inicio,
                               @Param("fim") LocalDate fim);

    @Query("SELECT new map(p.forma_pagamento AS forma, SUM(p.valor) AS total) FROM Pagamentos p " +
           "WHERE p.ativo = true AND p.conta_id.ativo = false " +
           "AND p.conta_id.data_abertura BETWEEN :inicio AND :fim " +
           "GROUP BY p.forma_pagamento")
    List<Map<String, Object>> somarPorForma(@Param("inicio") LocalDate inicio,
                                            @Param("fim") LocalDate fim);
    
    @Query("SELECT p FROM Pagamentos p WHERE p.conta_id.id = :contaId AND p.ativo = true ORDER BY p.id ASC")
    List<Pagamentos> listarAtivosPorConta(@Param("contaId") Integer contaId);
    
    @Query("SELECT COUNT(p) > 0 FROM Pagamentos p WHERE p.conta_id.id = :contaId")
    boolean existeAlgumPagamentoNaConta(@Param("contaId") Integer contaId);
}
