package com.Trabalho.MyBar.dto;

public class RegistrarEntregaRequestDTO {
    private Integer codigoGarcom;
    private Integer codigoAtendente;
    private String senhaAtendente;

    public Integer getCodigoGarcom() { return codigoGarcom; }
    public void setCodigoGarcom(Integer codigoGarcom) { this.codigoGarcom = codigoGarcom; }

    public Integer getCodigoAtendente() { return codigoAtendente; }
    public void setCodigoAtendente(Integer codigoAtendente) { this.codigoAtendente = codigoAtendente; }

    public String getSenhaAtendente() { return senhaAtendente; }
    public void setSenhaAtendente(String senhaAtendente) { this.senhaAtendente = senhaAtendente; }
}