package com.Trabalho.MyBar.dto;

public class LancarItemRequestDTO {
    private Integer codigoItem;
    private Integer quantidade;
    private Integer codigoGarcom;
    private String senhaGarcom;

    public Integer getCodigoItem() { return codigoItem; }
    public void setCodigoItem(Integer codigoItem) { this.codigoItem = codigoItem; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public Integer getCodigoGarcom() { return codigoGarcom; }
    public void setCodigoGarcom(Integer codigoGarcom) { this.codigoGarcom = codigoGarcom; }

    public String getSenhaGarcom() { return senhaGarcom; }
    public void setSenhaGarcom(String senhaGarcom) { this.senhaGarcom = senhaGarcom; }
}