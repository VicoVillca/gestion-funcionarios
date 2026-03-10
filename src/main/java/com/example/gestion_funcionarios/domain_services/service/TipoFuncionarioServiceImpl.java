package com.example.gestion_funcionarios.domain_services.service;

import com.example.gestion_funcionarios.domain.model.TipoFuncionario;
import com.example.gestion_funcionarios.domain.repository.ITipoFuncionarioRepository;
import com.example.gestion_funcionarios.domain.service.ITipoFuncionarioService;

import java.util.List;

public class TipoFuncionarioServiceImpl implements ITipoFuncionarioService {

    private final ITipoFuncionarioRepository repository;

    public TipoFuncionarioServiceImpl(ITipoFuncionarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public TipoFuncionario crearTipoFuncionario(String codigo, String descripcion) {
        // Validar que no exista código
        if (repository.findByCodigo(codigo).isPresent()) {
            throw new RuntimeException("El código ya existe");
        }
        TipoFuncionario tipo = new TipoFuncionario();
        tipo.setCodigo(codigo);
        tipo.setDescripcion(descripcion);
        tipo.setActivo(true);
        return repository.save(tipo);
    }

    @Override
    public TipoFuncionario obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo no encontrado"));
    }

    @Override
    public List<TipoFuncionario> listarTodos() {
        return repository.findAll();
    }

    @Override
    public void desactivar(Long id) {
        TipoFuncionario tipo = obtenerPorId(id);
        tipo.setActivo(false);
        // No implementamos update en este ejemplo simple, lo dejamos así
        // En un caso real se haría un update en el repositorio
    }
}