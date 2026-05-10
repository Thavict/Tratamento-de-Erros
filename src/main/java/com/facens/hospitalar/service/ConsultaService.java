package com.facens.hospitalar.service;

import com.facens.hospitalar.dto.ConsultaRequestDTO;
import com.facens.hospitalar.dto.ConsultaResponseDTO;
import com.facens.hospitalar.exception.RecursoNaoEncontradoException;
import com.facens.hospitalar.model.*;
import com.facens.hospitalar.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConsultaService {

    @Autowired
    private ConsultaRepository consultaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    @Autowired
    private ConvenioRepository convenioRepository;

    @Autowired
    private ReceitaRepository receitaRepository;

    private ConsultaResponseDTO toDTO(Consulta consulta) {
        ConsultaResponseDTO dto = new ConsultaResponseDTO();
        dto.setId(consulta.getId());
        dto.setDataHora(consulta.getDataHora());
        dto.setMotivo(consulta.getMotivo());
        dto.setValor(consulta.getValor());

        if (consulta.getPaciente() != null)
            dto.setNomePaciente(consulta.getPaciente().getNome());
        if (consulta.getMedico() != null)
            dto.setNomeMedico(consulta.getMedico().getNome());
        if (consulta.getConvenio() != null)
            dto.setNomeConvenio(consulta.getConvenio().getNome());

        return dto;
    }

    private Consulta toEntity(ConsultaRequestDTO dto) {
        Consulta consulta = new Consulta();
        consulta.setDataHora(dto.getDataHora());
        consulta.setMotivo(dto.getMotivo());
        consulta.setValor(dto.getValor());

        if (dto.getPacienteId() != null)
            pacienteRepository.findById(dto.getPacienteId())
                    .ifPresent(consulta::setPaciente);
        if (dto.getMedicoId() != null)
            medicoRepository.findById(dto.getMedicoId())
                    .ifPresent(consulta::setMedico);
        if (dto.getConvenioId() != null)
            convenioRepository.findById(dto.getConvenioId())
                    .ifPresent(consulta::setConvenio);
        if (dto.getReceitaId() != null)
            receitaRepository.findById(dto.getReceitaId())
                    .ifPresent(consulta::setReceita);

        return consulta;
    }

    public List<ConsultaResponseDTO> listarTodos() {
        return consultaRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ConsultaResponseDTO buscarPorId(Long id) {
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Consulta não encontrada com id: " + id));
        return toDTO(consulta);
    }

    public ConsultaResponseDTO salvar(ConsultaRequestDTO dto) {
        Consulta consulta = toEntity(dto);
        return toDTO(consultaRepository.save(consulta));
    }

    public ConsultaResponseDTO atualizar(Long id, ConsultaRequestDTO dto) {
        consultaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Consulta não encontrada com id: " + id));
        Consulta consulta = toEntity(dto);
        consulta.setId(id);
        return toDTO(consultaRepository.save(consulta));
    }

    public void excluir(Long id) {
        consultaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Consulta não encontrada com id: " + id));
        consultaRepository.deleteById(id);
    }
}