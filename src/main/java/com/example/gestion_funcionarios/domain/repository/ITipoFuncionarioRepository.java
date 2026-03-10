package com.example.gestion_funcionarios.domain.repository;


import com.example.gestion_funcionarios.domain.model.TipoFuncionario;

import java.util.List;
import java.util.Optional;

public interface ITipoFuncionarioRepository {
    TipoFuncionario save(TipoFuncionario tipo);
    Optional<TipoFuncionario> findById(Long id);
    List<TipoFuncionario> findAll();
    void deleteById(Long id);
    Optional<TipoFuncionario> findByCodigo(String codigo);
}