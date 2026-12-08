package com.Trabalho.MyBar.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity 
@Table(name="cliente") 
public class Cliente {
    @Id 
    @Column(name="cpf", length = 11, nullable = false)
    private String cpf;

    @Column(name="nome", length = 255, nullable = false)
    private String nome;

    @Column(name="celular", length = 15, nullable=false)
    private String telefone;

    @Column(name="sexo", length = 10, nullable=false)
    private String sexo;

    
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    
}
