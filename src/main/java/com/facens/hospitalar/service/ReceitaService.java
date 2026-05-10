package com.facens.hospitalar.service;

import com.facens.hospitalar.dto.ReceitaRequestDTO;
import com.facens.hospitalar.dto.ReceitaResponseDTO;
import com.facens.hospitalar.model.Receita;
import com.facens.hospitalar.repository.ReceitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReceitaService {

    @Autowired
    private ReceitaRepository receitaRepository;

    private ReceitaResponseDTO toDTO(Receita receita) {
        ReceitaResponseDTO dto = new ReceitaResponseDTO();
        dto.setId(receita.getId());
        dto.setMedicamento(receita.getMedicamento());
        dto.setDosagem(receita.getDosagem());
        dto.setDuracaoDias(receita.getDuracaoDias());
        return dto;
    }

    private Receita toEntity(ReceitaRequestDTO dto) {
        Receita receita = new Receita();
        receita.setMedicamento(dto.getMedicamento());
        receita.setDosagem(dto.getDosagem());
        receita.setDuracaoDias(dto.getDuracaoDias());
        return receita;
    }

    public List<ReceitaResponseDTO> listarTodos() {
        return receitaRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<ReceitaResponseDTO> buscarPorId(Long id) {
        return receitaRepository.findById(id).map(this::toDTO);
    }

    public ReceitaResponseDTO salvar(ReceitaRequestDTO dto) {
        Receita receita = toEntity(dto);
        return toDTO(receitaRepository.save(receita));
    }

    public ReceitaResponseDTO atualizar(Long id, ReceitaRequestDTO dto) {
        Receita receita = toEntity(dto);
        receita.setId(id);
        return toDTO(receitaRepository.save(receita));
    }

    public void excluir(Long id) {
        receitaRepository.deleteById(id);
    }
}