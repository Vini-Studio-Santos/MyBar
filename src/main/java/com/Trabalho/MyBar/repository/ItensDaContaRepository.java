package com.Trabalho.MyBar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Trabalho.MyBar.model.ItensDaConta;

public interface ItensDaContaRepository extends JpaRepository<ItensDaConta, Integer>{
    @Query("SELECT COUNT(item) > 0 FROM ItensDaConta item WHERE item.item_cardapio_codigo.codigo = :codigoDoItem")
    boolean existeLancamentoDoItem(@Param("codigoDoItem") Integer codigoDoItem);
}
