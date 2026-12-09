package com.Trabalho.MyBar.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class PedidoOperacionalDTO {
    private Integer id;
    private Integer numeroConta;
    private String nomeCliente;
    private String tipoItem;
    private String descricaoItem;
    private Integer quantidade;
    private boolean cozinha;
    private LocalDate dataSolicitacao;
    private LocalTime horaSolicitacao;
    private String status;
    private boolean podeReceber;
    private boolean podeEntregar;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getNumeroConta() { return numeroConta; }
    public void setNumeroConta(Integer numeroConta) { this.numeroConta = numeroConta; }

    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }

    public String getTipoItem() { return tipoItem; }
    public void setTipoItem(String tipoItem) { this.tipoItem = tipoItem; }

    public String getDescricaoItem() { return descricaoItem; }
    public void setDescricaoItem(String descricaoItem) { this.descricaoItem = descricaoItem; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public boolean isCozinha() { return cozinha; }
    public void setCozinha(boolean cozinha) { this.cozinha = cozinha; }

    public LocalDate getDataSolicitacao() { return dataSolicitacao; }
    public void setDataSolicitacao(LocalDate dataSolicitacao) { this.dataSolicitacao = dataSolicitacao; }

    public LocalTime getHoraSolicitacao() { return horaSolicitacao; }
    public void setHoraSolicitacao(LocalTime horaSolicitacao) { this.horaSolicitacao = horaSolicitacao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean isPodeReceber() { return podeReceber; }
    public void setPodeReceber(boolean podeReceber) { this.podeReceber = podeReceber; }

    public boolean isPodeEntregar() { return podeEntregar; }
    public void setPodeEntregar(boolean podeEntregar) { this.podeEntregar = podeEntregar; }
}