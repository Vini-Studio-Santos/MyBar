package com.Trabalho.MyBar.dto;

import java.math.BigDecimal;

public class PagamentoRequestDTO {
    private String formaPagamento;
    private BigDecimal valor;
    private Integer codigoGarcom;
    private String senhaGarcom;

    public String getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(String formaPagamento) { this.formaPagamento = formaPagamento; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }

    public Integer getCodigoGarcom() { return codigoGarcom; }
    public void setCodigoGarcom(Integer codigoGarcom) { this.codigoGarcom = codigoGarcom; }

    public String getSenhaGarcom() { return senhaGarcom; }
    public void setSenhaGarcom(String senhaGarcom) { this.senhaGarcom = senhaGarcom; }
}