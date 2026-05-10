package com.facens.hospitalar.controller;

import com.facens.hospitalar.model.Convenio;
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
    public List<Convenio> listarTodos() {
        return convenioService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Convenio> buscarPorId(@PathVariable Long id) {
        return convenioService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Convenio criar(@RequestBody Convenio convenio) {
        return convenioService.salvar(convenio);
    }

    @PutMapping("/{id}")
    public Convenio atualizar(@PathVariable Long id, @RequestBody Convenio convenio) {
        return convenioService.atualizar(id, convenio);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        convenioService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
