package com.Trabalho.MyBar.model;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity 
@Table(name="itens_conta") 
public class ItensDaConta {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", nullable = false)
    private Integer id;

    @ManyToOne
    @JoinColumn(name="conta_id", referencedColumnName = "id", nullable = false)
    private Conta conta_id;

    @ManyToOne
    @JoinColumn(name="item_cardapio_codigo", referencedColumnName = "codigo", nullable = false)
    private ItemDeCardapio item_cardapio_codigo;

    @Column (name="quantidade", nullable = false)
    private Integer quantidade;

    @Column(name= "ativo", nullable = false)
    private boolean ativo;

    @ManyToOne
    @JoinColumn(name="garcom_lancamento", referencedColumnName = "codigo", nullable = false)
    private Usuario garcom_lancamento;

    @ManyToOne
    @JoinColumn(name="garcom_remocao", referencedColumnName = "codigo", nullable = true)
    private Usuario garcom_remocao;

    @JsonFormat(pattern = "dd/MM/yyyy") 
    @Column(name = "data_solicitacao", nullable = false)
    private LocalDate data_solicitacao;

    @JsonFormat(pattern = "HH:mm") 
    @Column(name = "hora_solicitacao", nullable = false)
    private LocalTime hora_solicitacao;

    @JsonFormat(pattern = "dd/MM/yyyy") 
    @Column(name = "data_recebimento_cozinha", nullable = true)
    private LocalDate data_recebimento_cozinha;

    @JsonFormat(pattern = "HH:mm") 
    @Column(name = "hora_recebimento_cozinha", nullable = true)
    private LocalTime hora_recebimento_cozinha;

    @JsonFormat(pattern = "dd/MM/yyyy") 
    @Column(name = "data_entrega_cozinha", nullable = true)
    private LocalDate data_entrega_cozinha;

    @JsonFormat(pattern = "HH:mm") 
    @Column(name = "hora_entrega_cozinha", nullable = true)
    private LocalTime hora_entrega_cozinha;

    @JsonFormat(pattern = "dd/MM/yyyy") 
    @Column(name = "data_recebimento_bar", nullable = true)
    private LocalDate data_recebimento_bar;

    @JsonFormat(pattern = "HH:mm") 
    @Column(name = "hora_recebimento_bar", nullable = true)
    private LocalTime hora_recebimento_bar;

    @JsonFormat(pattern = "dd/MM/yyyy") 
    @Column(name = "data_entrega_bar", nullable = true)
    private LocalDate data_entrega_bar;

    @JsonFormat(pattern = "HH:mm") 
    @Column(name = "hora_entrega_bar", nullable = true)
    private LocalTime hora_entrega_bar;

    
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

    public ItemDeCardapio getItem_cardapio_codigo() {
        return item_cardapio_codigo;
    }

    public void setItem_cardapio_codigo(ItemDeCardapio item_cardapio_codigo) {
        this.item_cardapio_codigo = item_cardapio_codigo;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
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

    public Usuario getGarcom_remocao() {
        return garcom_remocao;
    }

    public void setGarcom_remocao(Usuario garcom_remocao) {
        this.garcom_remocao = garcom_remocao;
    }

    public LocalDate getData_solicitacao() {
        return data_solicitacao;
    }

    public void setData_solicitacao(LocalDate data_solicitacao) {
        this.data_solicitacao = data_solicitacao;
    }

    public LocalTime getHora_solicitacao() {
        return hora_solicitacao;
    }

    public void setHora_solicitacao(LocalTime hora_solicitacao) {
        this.hora_solicitacao = hora_solicitacao;
    }

    public LocalDate getData_recebimento_cozinha() {
        return data_recebimento_cozinha;
    }

    public void setData_recebimento_cozinha(LocalDate data_recebimento_cozinha) {
        this.data_recebimento_cozinha = data_recebimento_cozinha;
    }

    public LocalTime getHora_recebimento_cozinha() {
        return hora_recebimento_cozinha;
    }

    public void setHora_recebimento_cozinha(LocalTime hora_recebimento_cozinha) {
        this.hora_recebimento_cozinha = hora_recebimento_cozinha;
    }

    public LocalDate getData_entrega_cozinha() {
        return data_entrega_cozinha;
    }

    public void setData_entrega_cozinha(LocalDate data_entrega_cozinha) {
        this.data_entrega_cozinha = data_entrega_cozinha;
    }

    public LocalTime getHora_entrega_cozinha() {
        return hora_entrega_cozinha;
    }

    public void setHora_entrega_cozinha(LocalTime hora_entrega_cozinha) {
        this.hora_entrega_cozinha = hora_entrega_cozinha;
    }

    public LocalDate getData_recebimento_bar() {
        return data_recebimento_bar;
    }

    public void setData_recebimento_bar(LocalDate data_recebimento_bar) {
        this.data_recebimento_bar = data_recebimento_bar;
    }

    public LocalTime getHora_recebimento_bar() {
        return hora_recebimento_bar;
    }

    public void setHora_recebimento_bar(LocalTime hora_recebimento_bar) {
        this.hora_recebimento_bar = hora_recebimento_bar;
    }

    public LocalDate getData_entrega_bar() {
        return data_entrega_bar;
    }

    public void setData_entrega_bar(LocalDate data_entrega_bar) {
        this.data_entrega_bar = data_entrega_bar;
    }

    public LocalTime getHora_entrega_bar() {
        return hora_entrega_bar;
    }

    public void setHora_entrega_bar(LocalTime hora_entrega_bar) {
        this.hora_entrega_bar = hora_entrega_bar;
    }

    
}
