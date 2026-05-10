package com.facens.hospitalar.controller;

import com.facens.hospitalar.dto.ProntuarioRequestDTO;
import com.facens.hospitalar.dto.ProntuarioResponseDTO;
import com.facens.hospitalar.service.ProntuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prontuarios")
public class ProntuarioController {

    @Autowired
    private ProntuarioService prontuarioService;

    @GetMapping
    public List<ProntuarioResponseDTO> listarTodos() {
        return prontuarioService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProntuarioResponseDTO> buscarPorId(@PathVariable Long id) {
        return prontuarioService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProntuarioResponseDTO criar(@RequestBody ProntuarioRequestDTO dto) {
        return prontuarioService.salvar(dto);
    }

    @PutMapping("/{id}")
    public ProntuarioResponseDTO atualizar(@PathVariable Long id, @RequestBody ProntuarioRequestDTO dto) {
        return prontuarioService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        prontuarioService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}