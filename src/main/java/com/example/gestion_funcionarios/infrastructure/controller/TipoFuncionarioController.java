package com.example.gestion_funcionarios.infrastructure.controller;

import com.example.gestion_funcionarios.application.dto.TipoFuncionarioRequestDTO;
import com.example.gestion_funcionarios.application.dto.TipoFuncionarioResponseDTO;
import com.example.gestion_funcionarios.application.service.ITipoFuncionarioApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipo-funcionario")
public class TipoFuncionarioController {

    private final ITipoFuncionarioApplicationService applicationService;

    public TipoFuncionarioController(ITipoFuncionarioApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<TipoFuncionarioResponseDTO> crear(@RequestBody TipoFuncionarioRequestDTO request) {
        TipoFuncionarioResponseDTO response = applicationService.crear(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoFuncionarioResponseDTO> obtener(@PathVariable Long id) {
        TipoFuncionarioResponseDTO response = applicationService.obtenerPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<TipoFuncionarioResponseDTO>> listar() {
        List<TipoFuncionarioResponseDTO> response = applicationService.listarTodos();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        applicationService.desactivar(id);
        return ResponseEntity.noContent().build();
    }
}