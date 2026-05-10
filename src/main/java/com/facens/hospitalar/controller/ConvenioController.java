package com.facens.hospitalar.controller;

import com.facens.hospitalar.dto.ConvenioRequestDTO;
import com.facens.hospitalar.dto.ConvenioResponseDTO;
import com.facens.hospitalar.service.ConvenioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/convenios")
public class ConvenioController {

    @Autowired
    private ConvenioService convenioService;

    @GetMapping
    public List<ConvenioResponseDTO> listarTodos() {
        return convenioService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConvenioResponseDTO> buscarPorId(@PathVariable Long id) {
        return convenioService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ConvenioResponseDTO criar(@RequestBody ConvenioRequestDTO dto) {
        return convenioService.salvar(dto);
    }

    @PutMapping("/{id}")
    public ConvenioResponseDTO atualizar(@PathVariable Long id, @RequestBody ConvenioRequestDTO dto) {
        return convenioService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        convenioService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}