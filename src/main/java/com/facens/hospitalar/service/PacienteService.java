package com.facens.hospitalar.service;

import com.facens.hospitalar.dto.PacienteRequestDTO;
import com.facens.hospitalar.dto.PacienteResponseDTO;
import com.facens.hospitalar.model.Paciente;
import com.facens.hospitalar.repository.PacienteRepository;
import com.facens.hospitalar.repository.ProntuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private ProntuarioRepository prontuarioRepository;

    private PacienteResponseDTO toDTO(Paciente paciente) {
        PacienteResponseDTO dto = new PacienteResponseDTO();
        dto.setId(paciente.getId());
        dto.setNome(paciente.getNome());
        dto.setTelefone(paciente.getTelefone());
        return dto;
    }

    private Paciente toEntity(PacienteRequestDTO dto) {
        Paciente paciente = new Paciente();
        paciente.setNome(dto.getNome());
        paciente.setCpf(dto.getCpf());
        paciente.setTelefone(dto.getTelefone());

        if (dto.getProntuarioId() != null)
            prontuarioRepository.findById(dto.getProntuarioId())
                    .ifPresent(paciente::setProntuario);

        return paciente;
    }

    public List<PacienteResponseDTO> listarTodos() {
        return pacienteRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<PacienteResponseDTO> buscarPorId(Long id) {
        return pacienteRepository.findById(id).map(this::toDTO);
    }

    public PacienteResponseDTO salvar(PacienteRequestDTO dto) {
        Paciente paciente = toEntity(dto);
        return toDTO(pacienteRepository.save(paciente));
    }

    public PacienteResponseDTO atualizar(Long id, PacienteRequestDTO dto) {
        Paciente paciente = toEntity(dto);
        paciente.setId(id);
        return toDTO(pacienteRepository.save(paciente));
    }

    public void excluir(Long id) {
        pacienteRepository.deleteById(id);
    }
}