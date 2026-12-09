package com.Trabalho.MyBar.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import com.Trabalho.MyBar.model.Conta;

public class ContaResponseDTO {
    private Integer id;
    private Integer numero;
    private boolean aberta;
    private LocalDate dataAbertura;
    private LocalTime horaAbertura;
    private String cpf;
    private String nomeCliente;
    private String celular;
    private String sexo;
    private Integer codigoGarcom;
    private String nomeGarcom;

    public static ContaResponseDTO fromEntity(Conta conta) {
        ContaResponseDTO dto = new ContaResponseDTO();
        dto.setId(conta.getId());
        dto.setNumero(conta.getNumero());
        dto.setAberta(conta.isAtivo());
        dto.setDataAbertura(conta.getData_abertura());
        dto.setHoraAbertura(conta.getHora_abertura());
        if (conta.getCliente_cpf() != null) {
            dto.setCpf(conta.getCliente_cpf().getCpf());
            dto.setNomeCliente(conta.getCliente_cpf().getNome());
            dto.setCelular(conta.getCliente_cpf().getTelefone());
            dto.setSexo(conta.getCliente_cpf().getSexo());
        }
        if (conta.getCodigo_garcom_abertura() != null) {
            dto.setCodigoGarcom(conta.getCodigo_garcom_abertura().getCodigo());
            dto.setNomeGarcom(conta.getCodigo_garcom_abertura().getNome());
        }
        return dto;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }

    public boolean isAberta() { return aberta; }
    public void setAberta(boolean aberta) { this.aberta = aberta; }

    public LocalDate getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDate dataAbertura) { this.dataAbertura = dataAbertura; }

    public LocalTime getHoraAbertura() { return horaAbertura; }
    public void setHoraAbertura(LocalTime horaAbertura) { this.horaAbertura = horaAbertura; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }

    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public Integer getCodigoGarcom() { return codigoGarcom; }
    public void setCodigoGarcom(Integer codigoGarcom) { this.codigoGarcom = codigoGarcom; }

    public String getNomeGarcom() { return nomeGarcom; }
    public void setNomeGarcom(String nomeGarcom) { this.nomeGarcom = nomeGarcom; }
}