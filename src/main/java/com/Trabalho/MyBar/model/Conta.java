package com.Trabalho.MyBar.model;

import java.time.LocalDate;
import java.time.LocalTime;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name="conta")
public class Conta {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", nullable = false)
    private Integer id;

    @Column(name="numero", nullable = false)
    private Integer numero;

    @Column(name="ativo", nullable = false)
    private boolean ativo;

    @JsonFormat(pattern = "dd/MM/yyyy") // Garante o formato no JSON/API
    @Column(name = "data_abertura", nullable = false)
    private LocalDate data_abertura;

    @JsonFormat(pattern = "HH:mm") 
    @Column(name = "hora_abertura", nullable = false)
    private LocalTime hora_abertura;

    @ManyToOne 
    @JoinColumn(name = "cliente_cpf", referencedColumnName = "cpf", nullable = false)
    private Cliente cliente_cpf;

    @ManyToOne 
    @JoinColumn(name= "codigo_garcom", referencedColumnName = "codigo", nullable = false)
    private Usuario codigo_garcom_abertura;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public LocalDate getData_abertura() {
        return data_abertura;
    }

    public void setData_abertura(LocalDate data_abertura) {
        this.data_abertura = data_abertura;
    }

    public LocalTime getHora_abertura() {
        return hora_abertura;
    }

    public void setHora_abertura(LocalTime hora_abertura) {
        this.hora_abertura = hora_abertura;
    }

    public Cliente getCliente_cpf() {
        return cliente_cpf;
    }

    public void setCliente_cpf(Cliente cliente_cpf) {
        this.cliente_cpf = cliente_cpf;
    }

    public Usuario getCodigo_garcom_abertura() {
        return codigo_garcom_abertura;
    }

    public void setCodigo_garcom_abertura(Usuario codigo_garcom_abertura) {
        this.codigo_garcom_abertura = codigo_garcom_abertura;
    }
    
}
