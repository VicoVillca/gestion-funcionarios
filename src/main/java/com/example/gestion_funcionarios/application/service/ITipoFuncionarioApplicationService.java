package com.example.gestion_funcionarios.application.service;

import com.example.gestion_funcionarios.application.dto.TipoFuncionarioRequestDTO;
import com.example.gestion_funcionarios.application.dto.TipoFuncionarioResponseDTO;

import java.util.List;

public interface ITipoFuncionarioApplicationService {
    TipoFuncionarioResponseDTO crear(TipoFuncionarioRequestDTO request);
    TipoFuncionarioResponseDTO obtenerPorId(Long id);
    List<TipoFuncionarioResponseDTO> listarTodos();
    void desactivar(Long id);
}