package com.Trabalho.MyBar.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Trabalho.MyBar.model.TipoDeItem;

public interface TipoDeItemRepository extends JpaRepository<TipoDeItem, Integer>{

    @Query("""
        SELECT tipo
        FROM TipoDeItem tipo
        WHERE tipo.ativo = true
        AND (:descricao IS NULL
            OR TRIM(:descricao) = ''
            OR LOWER(tipo.descricao) LIKE LOWER(CONCAT('%', TRIM(:descricao), '%')))
        ORDER BY tipo.descricao ASC
        """)
    List<TipoDeItem> filtrarTipos(@Param("descricao") String descricao);
}