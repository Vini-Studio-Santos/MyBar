package com.Trabalho.MyBar.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name="configuracao")
public class Configuracao {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name="id", nullable = false)
    private Integer id;

    @Column(name = "valor_ingresso_masc", precision = 8, scale = 2, nullable = false)
    private BigDecimal valor_ingresso_masc;

    @Column(name = "valor_ingresso_femin", precision = 8, scale = 2, nullable = false)
    private BigDecimal valor_ingresso_femin;

    @Column(name="modo_operacao", length = 50, nullable = false)
    private String modo_operacao;

    @JsonFormat(pattern = "dd/MM/yyyy") 
    @Column(name = "data", nullable = false)
    private LocalDate data;

    @JsonFormat(pattern = "HH:mm") 
    @Column(name = "hora", nullable = false)
    private LocalTime hora;

    
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getValor_ingresso_masc() {
        return valor_ingresso_masc;
    }

    public void setValor_ingresso_masc(BigDecimal valor_ingresso_masc) {
        this.valor_ingresso_masc = valor_ingresso_masc;
    }

    public BigDecimal getValor_ingresso_femin() {
        return valor_ingresso_femin;
    }

    public void setValor_ingresso_femin(BigDecimal valor_ingresso_femin) {
        this.valor_ingresso_femin = valor_ingresso_femin;
    }

    public String getModo_operacao() {
        return modo_operacao;
    }

    public void setModo_operacao(String modo_operacao) {
        this.modo_operacao = modo_operacao;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }


    
}
