package com.facens.hospitalar.service;

import com.facens.hospitalar.model.Convenio;
import com.facens.hospitalar.repository.ConvenioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConvenioService {

    @Autowired
    private ConvenioRepository convenioRepository;

    public List<Convenio> listarTodos() {
        return convenioRepository.findAll();
    }

    public Optional<Convenio> buscarPorId(Long id) {
        return convenioRepository.findById(id);
    }

    public Convenio salvar(Convenio convenio) {
        return convenioRepository.save(convenio);
    }

    public Convenio atualizar(Long id, Convenio convenio) {
        convenio.setId(id);
        return convenioRepository.save(convenio);
    }

    public void excluir(Long id) {
        convenioRepository.deleteById(id);
    }
}
