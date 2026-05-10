package com.facens.hospitalar.service;

import com.facens.hospitalar.dto.ConvenioRequestDTO;
import com.facens.hospitalar.dto.ConvenioResponseDTO;
import com.facens.hospitalar.exception.RecursoNaoEncontradoException;
import com.facens.hospitalar.model.Convenio;
import com.facens.hospitalar.repository.ConvenioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConvenioService {

    @Autowired
    private ConvenioRepository convenioRepository;

    private ConvenioResponseDTO toDTO(Convenio convenio) {
        ConvenioResponseDTO dto = new ConvenioResponseDTO();
        dto.setId(convenio.getId());
        dto.setNome(convenio.getNome());
        dto.setCnpj(convenio.getCnpj());
        return dto;
    }

    private Convenio toEntity(ConvenioRequestDTO dto) {
        Convenio convenio = new Convenio();
        convenio.setNome(dto.getNome());
        convenio.setCnpj(dto.getCnpj());
        return convenio;
    }

    public List<ConvenioResponseDTO> listarTodos() {
        return convenioRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ConvenioResponseDTO buscarPorId(Long id) {
        Convenio convenio = convenioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Convenio não encontrado com id: " + id));
        return toDTO(convenio);
    }

    public ConvenioResponseDTO salvar(ConvenioRequestDTO dto) {
        Convenio convenio = toEntity(dto);
        return toDTO(convenioRepository.save(convenio));
    }

    public ConvenioResponseDTO atualizar(Long id, ConvenioRequestDTO dto) {
        convenioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Convenio não encontrado com id: " + id));
        Convenio convenio = toEntity(dto);
        convenio.setId(id);
        return toDTO(convenioRepository.save(convenio));
    }

    public void excluir(Long id) {
        convenioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Convenio não encontrado com id: " + id));
        convenioRepository.deleteById(id);
    }
}