package com.facens.hospitalar.dto;

import java.util.Date;

public class ConsultaRequestDTO {
    private Date dataHora;
    private String motivo;
    private double valor;
    private Long pacienteId;
    private Long medicoId;
    private Long convenioId;
    private Long receitaId;

    public Date getDataHora() { return dataHora; }
    public void setDataHora(Date dataHora) { this.dataHora = dataHora; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }

    public Long getMedicoId() { return medicoId; }
    public void setMedicoId(Long medicoId) { this.medicoId = medicoId; }

    public Long getConvenioId() { return convenioId; }
    public void setConvenioId(Long convenioId) { this.convenioId = convenioId; }

    public Long getReceitaId() { return receitaId; }
    public void setReceitaId(Long receitaId) { this.receitaId = receitaId; }
}
