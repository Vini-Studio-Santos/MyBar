package com.Trabalho.MyBar.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity 
@Table(name="item_cardapio") 
public class ItemDeCardapio {
    @Id 
    @Column(name="codigo", nullable = false)
    private Integer codigo;

    @Column(name="descricao", length = 255, nullable = false)
    private String descricao;

    @Column(name = "valor", precision = 8, scale = 2, nullable = false)
    private BigDecimal valor;

    @ManyToOne 
    @JoinColumn(name = "tipo_item_codigo", referencedColumnName = "codigo", nullable = false)
    private TipoDeItem tipo_item_codigo;

    @Column(name="ativo", nullable = false)
    private boolean ativo;

    
    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public TipoDeItem getTipo_item_codigo() {
        return tipo_item_codigo;
    }

    public void setTipo_item_codigo(TipoDeItem tipo_item_codigo) {
        this.tipo_item_codigo = tipo_item_codigo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    
}
