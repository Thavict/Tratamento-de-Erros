package com.facens.hospitalar.dto;

import java.util.Date;

public class ConsultaResponseDTO {
    private Long id;
    private Date dataHora;
    private String motivo;
    private double valor;
    private String nomePaciente;
    private String nomeMedico;
    private String nomeConvenio;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Date getDataHora() { return dataHora; }
    public void setDataHora(Date dataHora) { this.dataHora = dataHora; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public String getNomePaciente() { return nomePaciente; }
    public void setNomePaciente(String nomePaciente) { this.nomePaciente = nomePaciente; }

    public String getNomeMedico() { return nomeMedico; }
    public void setNomeMedico(String nomeMedico) { this.nomeMedico = nomeMedico; }

    public String getNomeConvenio() { return nomeConvenio; }
    public void setNomeConvenio(String nomeConvenio) { this.nomeConvenio = nomeConvenio; }
}
