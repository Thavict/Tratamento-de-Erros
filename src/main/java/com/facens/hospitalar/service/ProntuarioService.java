package com.facens.hospitalar.service;

import com.facens.hospitalar.model.Prontuario;
import com.facens.hospitalar.repository.ProntuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProntuarioService {

    @Autowired
    private ProntuarioRepository prontuarioRepository;

    public List<Prontuario> listarTodos() {
        return prontuarioRepository.findAll();
    }

    public Optional<Prontuario> buscarPorId(Long id) {
        return prontuarioRepository.findById(id);
    }

    public Prontuario salvar(Prontuario prontuario) {
        return prontuarioRepository.save(prontuario);
    }

    public Prontuario atualizar(Long id, Prontuario prontuario) {
        prontuario.setId(id);
        return prontuarioRepository.save(prontuario);
    }

    public void excluir(Long id) {
        prontuarioRepository.deleteById(id);
    }
}
