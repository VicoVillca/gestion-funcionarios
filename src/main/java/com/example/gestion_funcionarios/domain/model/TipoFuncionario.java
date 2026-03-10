package com.example.gestion_funcionarios.domain.model;

import lombok.Data;

@Data
public class TipoFuncionario {
    private Long id;
    private String codigo;
    private String descripcion;
    private Boolean activo; // true = activo, false = inactivo
}