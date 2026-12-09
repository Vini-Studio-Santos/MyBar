package com.Trabalho.MyBar.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Trabalho.MyBar.model.ItensDaConta;

public interface ItensDaContaRepository extends JpaRepository<ItensDaConta, Integer>{
    @Query("SELECT COUNT(item) > 0 FROM ItensDaConta item WHERE item.item_cardapio_codigo.codigo = :codigoDoItem")
    boolean existeLancamentoDoItem(@Param("codigoDoItem") Integer codigoDoItem);

    @Query("SELECT new map(tipo.descricao AS tipo, SUM(itens.quantidade * item_cardapio.valor) AS total) " +
       "FROM ItensDaConta itens " +
       "JOIN itens.item_cardapio_codigo item_cardapio " +
       "JOIN item_cardapio.tipo_item_codigo tipo " +
       "WHERE itens.ativo = true AND itens.conta_id.ativo = false " +
       "AND itens.conta_id.data_abertura BETWEEN :inicio AND :fim " +
       "GROUP BY tipo.descricao")
    List<Map<String, Object>> somarPorTipo(@Param("inicio") LocalDate inicio, @Param("fim") LocalDate fim);

    @Query("SELECT SUM(ROUND(i.quantidade * ic.valor * t.gorjeta, 2)) " +
       "FROM ItensDaConta i " +
       "JOIN i.item_cardapio_codigo ic " +
       "JOIN ic.tipo_item_codigo t " +
       "WHERE i.ativo = true AND i.conta_id.ativo = false " +
       "AND i.conta_id.data_abertura BETWEEN :inicio AND :fim")
    BigDecimal somarGorjetas(@Param("inicio") LocalDate inicio, @Param("fim") LocalDate fim);

    @Query("SELECT i FROM ItensDaConta i WHERE i.conta_id.id = :contaId AND i.ativo = true ORDER BY i.id ASC")
    List<ItensDaConta> listarAtivosPorConta(@Param("contaId") Integer contaId);

    @Query("SELECT COUNT(i) > 0 FROM ItensDaConta i WHERE i.conta_id.id = :contaId AND i.ativo = true")
    boolean existeItemAtivoNaConta(@Param("contaId") Integer contaId);

    @Query("SELECT COUNT(i) > 0 FROM ItensDaConta i WHERE i.conta_id.id = :contaId")
    boolean existeAlgumItemNaConta(@Param("contaId") Integer contaId);

    @Query("""
        SELECT i FROM ItensDaConta i
        WHERE i.ativo = true
          AND i.conta_id.ativo = true
          AND i.item_cardapio_codigo.tipo_item_codigo.cozinha = true
          AND (:numeroConta IS NULL OR i.conta_id.numero = :numeroConta)
        ORDER BY i.id ASC
    """)
    List<ItensDaConta> listarPedidosCozinha(@Param("numeroConta") Integer numeroConta);

    @Query("""
        SELECT i FROM ItensDaConta i
        WHERE i.ativo = true
          AND i.conta_id.ativo = true
          AND (:numeroConta IS NULL OR i.conta_id.numero = :numeroConta)
          AND (:cliente IS NULL OR LOWER(i.conta_id.cliente_cpf.nome) LIKE LOWER(CONCAT('%', :cliente, '%')))
        ORDER BY i.id ASC
    """)
    List<ItensDaConta> listarPedidosEntregas(
            @Param("numeroConta") Integer numeroConta,
            @Param("cliente") String cliente
    );
}
