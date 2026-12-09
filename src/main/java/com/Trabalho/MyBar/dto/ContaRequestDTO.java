package com.Trabalho.MyBar.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ContaRequestDTO {
    private String cpf;
    private String nome;
    private String celular;
    private String sexo;
    private LocalDate dataAbertura;
    private LocalTime horaAbertura;
    private Integer numero;
    private Integer codigoGarcom;
    private String senhaGarcom;

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public LocalDate getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDate dataAbertura) { this.dataAbertura = dataAbertura; }

    public LocalTime getHoraAbertura() { return horaAbertura; }
    public void setHoraAbertura(LocalTime horaAbertura) { this.horaAbertura = horaAbertura; }

    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }

    public Integer getCodigoGarcom() { return codigoGarcom; }
    public void setCodigoGarcom(Integer codigoGarcom) { this.codigoGarcom = codigoGarcom; }

    public String getSenhaGarcom() { return senhaGarcom; }
    public void setSenhaGarcom(String senhaGarcom) { this.senhaGarcom = senhaGarcom; }
}