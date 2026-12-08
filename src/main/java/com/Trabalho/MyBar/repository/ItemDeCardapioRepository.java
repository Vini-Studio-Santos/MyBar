package com.Trabalho.MyBar.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Trabalho.MyBar.model.ItemDeCardapio;

public interface ItemDeCardapioRepository extends JpaRepository<ItemDeCardapio, Integer>{
    
    @Query("""
        SELECT item
        FROM ItemDeCardapio item
        WHERE item.ativo = true
        AND (:codigoDoItem IS NULL OR item.codigo = :codigoDoItem)
        AND (:descricao IS NULL
            OR TRIM(:descricao) = ''
            OR LOWER(item.descricao) LIKE LOWER(CONCAT('%', TRIM(:descricao), '%')))
        AND (:codigoDoTipo IS NULL OR item.tipo_item_codigo.codigo = :codigoDoTipo)
        ORDER BY item.descricao ASC
        """)
		List<ItemDeCardapio> filtrarItensCardapio(
		    @Param("codigoDoItem") Integer codigo,
		    @Param("descricao") String descricao,
		    @Param("codigoDoTipo") Integer tipo_item_codigo
		);
    
    // Usado ao excluir um tipo: confere se existe algum item (ativo ou não) com esse tipo
    @Query("""
        SELECT COUNT(item) > 0
        FROM ItemDeCardapio item
        WHERE item.tipo_item_codigo.codigo = :codigoDoTipo
        """)
    boolean existeItemDoTipo(@Param("codigoDoTipo") Integer codigoDoTipo);
}
