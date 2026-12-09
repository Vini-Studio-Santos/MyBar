package com.Trabalho.MyBar.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity 
@Table(name="usuario") 
public class Usuario {
    @Id 
    @Column(name="codigo", nullable = false)
    private Integer codigo;

    @Column(name="nome", length = 255, nullable = false)
    private String nome;

    @Column(name="email", length = 125, nullable = false)
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name="senha", columnDefinition = "TEXT", nullable = false)
    private String senha;

    @Column(name="tipo", length = 125, nullable = false)
    private String tipo;

    @Column(name="ativo", nullable = false)
    private boolean ativo;

    
    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    
}
