package com.facens.hospitalar.service;

import com.facens.hospitalar.model.Medico;
import com.facens.hospitalar.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    public List<Medico> listarTodos() {
        return medicoRepository.findAll();
    }

    public Optional<Medico> buscarPorId(Long id) {
        return medicoRepository.findById(id);
    }

    public Medico salvar(Medico medico) {
        return medicoRepository.save(medico);
    }

    public Medico atualizar(Long id, Medico medico) {
        medico.setId(id);
        return medicoRepository.save(medico);
    }

    public void excluir(Long id) {
        medicoRepository.deleteById(id);
    }
}