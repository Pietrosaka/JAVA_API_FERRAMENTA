package com.ferramentas.api.controller;

import com.ferramentas.api.DTO.FerramentaDTO;
import com.ferramentas.api.Service.FerramentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ferramentas")
public class FerramentaController {

    @Autowired
    private FerramentaService service;

    @GetMapping
    public List<FerramentaDTO> all() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public FerramentaDTO one(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public FerramentaDTO newFerramenta(@RequestBody FerramentaDTO dto) {
        return service.salvar(dto);
    }

    @PutMapping("/{id}")
    public FerramentaDTO replaceFerramenta(@RequestBody FerramentaDTO dto, @PathVariable Long id) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteFerramenta(@PathVariable Long id) {
        service.deletar(id);
    }
}
