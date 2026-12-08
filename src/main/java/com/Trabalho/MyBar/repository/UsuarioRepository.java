package com.Trabalho.MyBar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Trabalho.MyBar.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{
    @Query("""
        SELECT usuario
        FROM Usuario usuario
        WHERE usuario.ativo = true
        AND (:nome IS NULL
            OR TRIM(:nome) = ''
            OR LOWER(usuario.nome) LIKE LOWER(CONCAT('%', TRIM(:nome), '%')))
        ORDER BY usuario.nome ASC
        """)
        List<Usuario> filtrarUsuarios(@Param("nome") String nome);
    
    @Query("""
        SELECT COUNT(usuario) > 0
        FROM Usuario usuario
        WHERE usuario.codigo = :codigoDoUsuario
        AND (
            EXISTS (SELECT 1 FROM Conta conta
                    WHERE conta.codigo_garcom_abertura.codigo = :codigoDoUsuario)
            OR EXISTS (SELECT 1 FROM ItensDaConta itens
                    WHERE itens.garcom_lancamento.codigo = :codigoDoUsuario
                    OR itens.garcom_remocao.codigo = :codigoDoUsuario)
            OR EXISTS (SELECT 1 FROM Pagamentos pagamento
                    WHERE pagamento.garcom_lancamento.codigo = :codigoDoUsuario
                    OR pagamento.garcom_exclusao.codigo = :codigoDoUsuario)
        )
        """)
        boolean existeRegistroVinculado(@Param("codigoDoUsuario") Integer codigoDoUsuario);
}
