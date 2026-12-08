package com.Trabalho.MyBar.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name="pagamentos")
public class Pagamentos {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", nullable= false)
    private Integer id;

    @ManyToOne 
    @JoinColumn (name= "conta_id", referencedColumnName = "id", nullable = false)
    private Conta conta_id;

    @Column(name = "valor", precision = 8, scale = 2, nullable = false)
    private BigDecimal valor;

    @Column(name = "forma_pagamento", length = 20, nullable = false)
    private String forma_pagamento;

    @Column (name="ativo", nullable = false)
    private boolean ativo;

    @ManyToOne 
    @JoinColumn (name = "garcom_lancamento", referencedColumnName = "codigo",nullable = false)
    private Usuario garcom_lancamento;

    @ManyToOne 
    @JoinColumn (name = "garcom_exclusao", referencedColumnName = "codigo",nullable = true)
    private Usuario garcom_exclusao;

    
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Conta getConta_id() {
        return conta_id;
    }

    public void setConta_id(Conta conta_id) {
        this.conta_id = conta_id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getForma_pagamento() {
        return forma_pagamento;
    }

    public void setForma_pagamento(String forma_pagamento) {
        this.forma_pagamento = forma_pagamento;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public Usuario getGarcom_lancamento() {
        return garcom_lancamento;
    }

    public void setGarcom_lancamento(Usuario garcom_lancamento) {
        this.garcom_lancamento = garcom_lancamento;
    }

    public Usuario getGarcom_exclusao() {
        return garcom_exclusao;
    }

    public void setGarcom_exclusao(Usuario garcom_exclusao) {
        this.garcom_exclusao = garcom_exclusao;
    }

    
}
