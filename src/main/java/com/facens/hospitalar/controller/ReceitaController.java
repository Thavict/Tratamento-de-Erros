package com.facens.hospitalar.controller;

import com.facens.hospitalar.dto.ReceitaRequestDTO;
import com.facens.hospitalar.dto.ReceitaResponseDTO;
import com.facens.hospitalar.service.ReceitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/receitas")
public class ReceitaController {

    @Autowired
    private ReceitaService receitaService;

    @GetMapping
    public List<ReceitaResponseDTO> listarTodos() {
        return receitaService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReceitaResponseDTO> buscarPorId(@PathVariable Long id) {
        return receitaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ReceitaResponseDTO criar(@RequestBody ReceitaRequestDTO dto) {
        return receitaService.salvar(dto);
    }

    @PutMapping("/{id}")
    public ReceitaResponseDTO atualizar(@PathVariable Long id, @RequestBody ReceitaRequestDTO dto) {
        return receitaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        receitaService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}