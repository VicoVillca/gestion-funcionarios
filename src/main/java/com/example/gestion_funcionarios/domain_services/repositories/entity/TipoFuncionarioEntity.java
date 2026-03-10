package com.example.gestion_funcionarios.domain_services.repositories.entity;


import lombok.Data;

@Data
public class TipoFuncionarioEntity {
    private Long id;
    private String codigo;
    private String descripcion;
    private Boolean activo;
}