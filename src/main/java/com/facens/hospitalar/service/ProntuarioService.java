package com.facens.hospitalar.service;

import com.facens.hospitalar.dto.ProntuarioRequestDTO;
import com.facens.hospitalar.dto.ProntuarioResponseDTO;
import com.facens.hospitalar.exception.RecursoNaoEncontradoException;
import com.facens.hospitalar.model.Prontuario;
import com.facens.hospitalar.repository.ProntuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProntuarioService {

    @Autowired
    private ProntuarioRepository prontuarioRepository;

    private ProntuarioResponseDTO toDTO(Prontuario prontuario) {
        ProntuarioResponseDTO dto = new ProntuarioResponseDTO();
        dto.setId(prontuario.getId());
        dto.setTipoSanguineo(prontuario.getTipoSanguineo());
        dto.setAlergia(prontuario.getAlergia());
        dto.setObservacoes(prontuario.getObservacoes());
        return dto;
    }

    private Prontuario toEntity(ProntuarioRequestDTO dto) {
        Prontuario prontuario = new Prontuario();
        prontuario.setTipoSanguineo(dto.getTipoSanguineo());
        prontuario.setAlergia(dto.getAlergia());
        prontuario.setObservacoes(dto.getObservacoes());
        return prontuario;
    }

    public List<ProntuarioResponseDTO> listarTodos() {
        return prontuarioRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProntuarioResponseDTO buscarPorId(Long id) {
        Prontuario prontuario = prontuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Prontuario não encontrado com id: " + id));
        return toDTO(prontuario);
    }

    public ProntuarioResponseDTO salvar(ProntuarioRequestDTO dto) {
        Prontuario prontuario = toEntity(dto);
        return toDTO(prontuarioRepository.save(prontuario));
    }

    public ProntuarioResponseDTO atualizar(Long id, ProntuarioRequestDTO dto) {
        prontuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Prontuario não encontrado com id: " + id));
        Prontuario prontuario = toEntity(dto);
        prontuario.setId(id);
        return toDTO(prontuarioRepository.save(prontuario));
    }

    public void excluir(Long id) {
        prontuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Prontuario não encontrado com id: " + id));
        prontuarioRepository.deleteById(id);
    }
}