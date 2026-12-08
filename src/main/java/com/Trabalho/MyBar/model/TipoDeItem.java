package com.Trabalho.MyBar.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity 
@Table(name="tipo_item") 
public class TipoDeItem {
    @Id 
    @Column(name="codigo", nullable = false)
    private Integer codigo;

    @Column(name="descricao", length = 255, nullable = false)
    private String descricao;

    @Column(name = "gorjeta", precision = 4, scale = 3, nullable = false)
    private BigDecimal gorjeta;

    @Column(name="cozinha", nullable = false)
    private boolean cozinha;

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

    public BigDecimal getGorjeta() {
        return gorjeta;
    }

    public void setGorjeta(BigDecimal gorjeta) {
        this.gorjeta = gorjeta;
    }

    public boolean getCozinha() {
        return cozinha;
    }

    public void setCozinha(boolean cozinha) {
        this.cozinha = cozinha;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    
}
