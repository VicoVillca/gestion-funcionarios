package com.example.gestion_funcionarios.application_services;

import com.example.gestion_funcionarios.application.dto.TipoFuncionarioRequestDTO;
import com.example.gestion_funcionarios.application.dto.TipoFuncionarioResponseDTO;
import com.example.gestion_funcionarios.application.service.ITipoFuncionarioApplicationService;
import com.example.gestion_funcionarios.domain.model.TipoFuncionario;
import com.example.gestion_funcionarios.domain.service.ITipoFuncionarioService;

import java.util.List;
import java.util.stream.Collectors;

public class TipoFuncionarioApplicationServiceImpl implements ITipoFuncionarioApplicationService {

    private final ITipoFuncionarioService domainService;

    public TipoFuncionarioApplicationServiceImpl(ITipoFuncionarioService domainService) {
        this.domainService = domainService;
    }

    @Override
    public TipoFuncionarioResponseDTO crear(TipoFuncionarioRequestDTO request) {
        TipoFuncionario tipo = domainService.crearTipoFuncionario(request.getCodigo(), request.getDescripcion());
        return TipoFuncionarioResponseDTO.fromDomain(tipo);
    }

    @Override
    public TipoFuncionarioResponseDTO obtenerPorId(Long id) {
        TipoFuncionario tipo = domainService.obtenerPorId(id);
        return TipoFuncionarioResponseDTO.fromDomain(tipo);
    }

    @Override
    public List<TipoFuncionarioResponseDTO> listarTodos() {
        return domainService.listarTodos().stream()
                .map(TipoFuncionarioResponseDTO::fromDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void desactivar(Long id) {
        domainService.desactivar(id);
    }
}