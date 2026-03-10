package com.example.gestion_funcionarios.domain.service;


import com.example.gestion_funcionarios.domain.model.TipoFuncionario;

import java.util.List;

public interface ITipoFuncionarioService {
    TipoFuncionario crearTipoFuncionario(String codigo, String descripcion);
    TipoFuncionario obtenerPorId(Long id);
    List<TipoFuncionario> listarTodos();
    void desactivar(Long id);
}