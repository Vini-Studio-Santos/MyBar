package com.Trabalho.MyBar.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.Trabalho.MyBar.model.Conta;

public interface ContaRepository extends JpaRepository<Conta, Integer> {

    @Query("SELECT COUNT(c) > 0 FROM Conta c WHERE c.cliente_cpf.cpf = :cpf AND c.ativo = true")
    boolean existeContaAbertaPorCpf(@Param("cpf") String cpf);

    @Query("SELECT COUNT(c) > 0 FROM Conta c WHERE c.numero = :numero AND c.ativo = true")
    boolean existeContaAbertaPorNumero(@Param("numero") Integer numero);

    @Query("SELECT COUNT(c) > 0 FROM Conta c WHERE c.numero = :numero AND c.ativo = true AND c.id <> :id")
    boolean existeOutraContaAbertaPorNumero(@Param("numero") Integer numero, @Param("id") Integer id);

    @Query("""
        SELECT c FROM Conta c
        WHERE (:numero IS NULL OR c.numero = :numero)
          AND (:cpf IS NULL OR c.cliente_cpf.cpf LIKE CONCAT('%', :cpf, '%'))
          AND (:nome IS NULL OR LOWER(c.cliente_cpf.nome) LIKE LOWER(CONCAT('%', :nome, '%')))
          AND (:aberta IS NULL OR c.ativo = :aberta)
        ORDER BY c.cliente_cpf.nome ASC
    """)
    List<Conta> pesquisarContas(
            @Param("numero") Integer numero,
            @Param("cpf") String cpf,
            @Param("nome") String nome,
            @Param("aberta") Boolean aberta
    );
    
    @Query("SELECT COUNT(c) FROM Conta c " +
            "WHERE c.ativo = false AND c.data_abertura BETWEEN :inicio AND :fim")
     long contarContasFechadas(@Param("inicio") LocalDate inicio,
                               @Param("fim") LocalDate fim);
}