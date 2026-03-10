package com.example.gestion_funcionarios.application.dto;

import com.example.gestion_funcionarios.domain.model.TipoFuncionario;
import lombok.Data;

@Data
public class TipoFuncionarioResponseDTO {
    private Long id;
    private String codigo;
    private String descripcion;
    private Boolean activo;

    public static TipoFuncionarioResponseDTO fromDomain(TipoFuncionario tipo) {
        TipoFuncionarioResponseDTO dto = new TipoFuncionarioResponseDTO();
        dto.setId(tipo.getId());
        dto.setCodigo(tipo.getCodigo());
        dto.setDescripcion(tipo.getDescripcion());
        dto.setActivo(tipo.getActivo());
        return dto;
    }
}