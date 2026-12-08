package com.Trabalho.MyBar.repository;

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
}
