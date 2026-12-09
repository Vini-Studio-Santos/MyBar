package com.Trabalho.MyBar.dto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalTime;
import com.Trabalho.MyBar.model.ItensDaConta;

public class ItemContaResponseDTO {
    private Integer id;
    private Integer codigoItem;
    private String descricao;
    private BigDecimal valorUnitario;
    private Integer quantidade;
    private BigDecimal valorTotal;
    private LocalDate dataSolicitacao;
    private LocalTime horaSolicitacao;

    public static ItemContaResponseDTO fromEntity(ItensDaConta ic) {
        ItemContaResponseDTO dto = new ItemContaResponseDTO();
        dto.setId(ic.getId());
        dto.setCodigoItem(ic.getItem_cardapio_codigo().getCodigo());
        dto.setDescricao(ic.getItem_cardapio_codigo().getDescricao());
        dto.setValorUnitario(ic.getItem_cardapio_codigo().getValor());
        dto.setQuantidade(ic.getQuantidade());
        dto.setValorTotal(
            ic.getItem_cardapio_codigo().getValor()
                .multiply(BigDecimal.valueOf(ic.getQuantidade()))
                .setScale(2, RoundingMode.HALF_UP)
        );
        dto.setDataSolicitacao(ic.getData_solicitacao());
        dto.setHoraSolicitacao(ic.getHora_solicitacao());
        return dto;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getCodigoItem() { return codigoItem; }
    public void setCodigoItem(Integer codigoItem) { this.codigoItem = codigoItem; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public BigDecimal getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(BigDecimal valorUnitario) { this.valorUnitario = valorUnitario; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }

    public LocalDate getDataSolicitacao() { return dataSolicitacao; }
    public void setDataSolicitacao(LocalDate dataSolicitacao) { this.dataSolicitacao = dataSolicitacao; }

    public LocalTime getHoraSolicitacao() { return horaSolicitacao; }
    public void setHoraSolicitacao(LocalTime horaSolicitacao) { this.horaSolicitacao = horaSolicitacao; }
}