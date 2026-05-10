package com.facens.hospitalar.service;

import com.facens.hospitalar.dto.MedicoRequestDTO;
import com.facens.hospitalar.dto.MedicoResponseDTO;
import com.facens.hospitalar.exception.RecursoNaoEncontradoException;
import com.facens.hospitalar.model.Medico;
import com.facens.hospitalar.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    private MedicoResponseDTO toDTO(Medico medico) {
        MedicoResponseDTO dto = new MedicoResponseDTO();
        dto.setId(medico.getId());
        dto.setNome(medico.getNome());
        dto.setEspecialidade(medico.getEspecialidade());
        dto.setCrm(medico.getCrm());
        return dto;
    }

    private Medico toEntity(MedicoRequestDTO dto) {
        Medico medico = new Medico();
        medico.setNome(dto.getNome());
        medico.setEspecialidade(dto.getEspecialidade());
        medico.setCrm(dto.getCrm());
        return medico;
    }

    public List<MedicoResponseDTO> listarTodos() {
        return medicoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public MedicoResponseDTO buscarPorId(Long id) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Medico não encontrado com id: " + id));
        return toDTO(medico);
    }

    public MedicoResponseDTO salvar(MedicoRequestDTO dto) {
        Medico medico = toEntity(dto);
        return toDTO(medicoRepository.save(medico));
    }

    public MedicoResponseDTO atualizar(Long id, MedicoRequestDTO dto) {
        medicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Medico não encontrado com id: " + id));
        Medico medico = toEntity(dto);
        medico.setId(id);
        return toDTO(medicoRepository.save(medico));
    }

    public void excluir(Long id) {
        medicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Medico não encontrado com id: " + id));
        medicoRepository.deleteById(id);
    }
}