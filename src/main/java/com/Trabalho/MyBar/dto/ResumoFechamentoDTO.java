package com.Trabalho.MyBar.dto;

import java.math.BigDecimal;
import java.util.List;

public class ResumoFechamentoDTO {

    public static class LinhaItemFechamento {
        private String codigo;
        private String descricao;
        private Integer quantidade;
        private BigDecimal valor;

        public LinhaItemFechamento(String codigo, String descricao, Integer quantidade, BigDecimal valor) {
            this.codigo = codigo;
            this.descricao = descricao;
            this.quantidade = quantidade;
            this.valor = valor;
        }

        public String getCodigo() { return codigo; }
        public String getDescricao() { return descricao; }
        public Integer getQuantidade() { return quantidade; }
        public BigDecimal getValor() { return valor; }
    }

    public static class LinhaPagamento {
        private Integer id;
        private String formaPagamento;
        private BigDecimal valor;

        public LinhaPagamento(Integer id, String formaPagamento, BigDecimal valor) {
            this.id = id;
            this.formaPagamento = formaPagamento;
            this.valor = valor;
        }

        public Integer getId() { return id; }
        public String getFormaPagamento() { return formaPagamento; }
        public BigDecimal getValor() { return valor; }
    }

    private Integer contaId;
    private Integer numeroConta;
    private String cpf;
    private String nomeCliente;
    private boolean aberta;
    private BigDecimal valorIngresso;
    private BigDecimal totalGorjeta;
    private BigDecimal valorTotal;
    private BigDecimal totalPagamentos;
    private BigDecimal saldoRestante;
    private List<LinhaItemFechamento> itens;
    private List<LinhaPagamento> pagamentos;

    public Integer getContaId() { return contaId; }
    public void setContaId(Integer contaId) { this.contaId = contaId; }

    public Integer getNumeroConta() { return numeroConta; }
    public void setNumeroConta(Integer numeroConta) { this.numeroConta = numeroConta; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }

    public boolean isAberta() { return aberta; }
    public void setAberta(boolean aberta) { this.aberta = aberta; }

    public BigDecimal getValorIngresso() { return valorIngresso; }
    public void setValorIngresso(BigDecimal valorIngresso) { this.valorIngresso = valorIngresso; }

    public BigDecimal getTotalGorjeta() { return totalGorjeta; }
    public void setTotalGorjeta(BigDecimal totalGorjeta) { this.totalGorjeta = totalGorjeta; }

    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }

    public BigDecimal getTotalPagamentos() { return totalPagamentos; }
    public void setTotalPagamentos(BigDecimal totalPagamentos) { this.totalPagamentos = totalPagamentos; }

    public BigDecimal getSaldoRestante() { return saldoRestante; }
    public void setSaldoRestante(BigDecimal saldoRestante) { this.saldoRestante = saldoRestante; }

    public List<LinhaItemFechamento> getItens() { return itens; }
    public void setItens(List<LinhaItemFechamento> itens) { this.itens = itens; }

    public List<LinhaPagamento> getPagamentos() { return pagamentos; }
    public void setPagamentos(List<LinhaPagamento> pagamentos) { this.pagamentos = pagamentos; }
}