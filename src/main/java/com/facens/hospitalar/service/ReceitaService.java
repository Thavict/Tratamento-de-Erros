package com.facens.hospitalar.service;

import com.facens.hospitalar.model.Receita;
import com.facens.hospitalar.repository.ReceitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReceitaService {

    @Autowired
    private ReceitaRepository receitaRepository;

    public List<Receita> listarTodos() {
        return receitaRepository.findAll();
    }

    public Optional<Receita> buscarPorId(Long id) {
        return receitaRepository.findById(id);
    }

    public Receita salvar(Receita receita) {
        return receitaRepository.save(receita);
    }

    public Receita atualizar(Long id, Receita receita) {
        receita.setId(id);
        return receitaRepository.save(receita);
    }

    public void excluir(Long id) {
        receitaRepository.deleteById(id);
    }
}
