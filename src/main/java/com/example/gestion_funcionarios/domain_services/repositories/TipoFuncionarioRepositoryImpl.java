package com.example.gestion_funcionarios.domain_services.repositories;

import com.example.gestion_funcionarios.domain.model.TipoFuncionario;
import com.example.gestion_funcionarios.domain.repository.ITipoFuncionarioRepository;
import com.example.gestion_funcionarios.domain_services.repositories.entity.TipoFuncionarioEntity;
import org.sql2o.Connection;
import org.sql2o.Sql2o;
import javax.sql.DataSource;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TipoFuncionarioRepositoryImpl implements ITipoFuncionarioRepository {

    private final Sql2o sql2o;

    public TipoFuncionarioRepositoryImpl(DataSource dataSource) {
        this.sql2o = new Sql2o(dataSource);
    }

    @Override
    public TipoFuncionario save(TipoFuncionario tipo) {
        String sql = "INSERT INTO tipo_funcionario (codigo, descripcion, activo) VALUES (:codigo, :descripcion, :activo)";
        try (Connection con = sql2o.open()) {
            Long id = con.createQuery(sql, true)
                    .addParameter("codigo", tipo.getCodigo())
                    .addParameter("descripcion", tipo.getDescripcion())
                    .addParameter("activo", tipo.getActivo())
                    .executeUpdate()
                    .getKey(Long.class);
            tipo.setId(id);
            return tipo;
        }
    }

    @Override
    public Optional<TipoFuncionario> findById(Long id) {
        String sql = "SELECT * FROM tipo_funcionario WHERE id = :id";
        try (Connection con = sql2o.open()) {
            TipoFuncionarioEntity entity = con.createQuery(sql)
                    .addParameter("id", id)
                    .executeAndFetchFirst(TipoFuncionarioEntity.class);
            return Optional.ofNullable(entity).map(this::toDomain);
        }
    }

    @Override
    public List<TipoFuncionario> findAll() {
        String sql = "SELECT * FROM tipo_funcionario";
        try (Connection con = sql2o.open()) {
            List<TipoFuncionarioEntity> entities = con.createQuery(sql)
                    .executeAndFetch(TipoFuncionarioEntity.class);
            return entities.stream().map(this::toDomain).collect(Collectors.toList());
        }
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM tipo_funcionario WHERE id = :id";
        try (Connection con = sql2o.open()) {
            con.createQuery(sql).addParameter("id", id).executeUpdate();
        }
    }

    @Override
    public Optional<TipoFuncionario> findByCodigo(String codigo) {
        String sql = "SELECT * FROM tipo_funcionario WHERE codigo = :codigo";
        try (Connection con = sql2o.open()) {
            TipoFuncionarioEntity entity = con.createQuery(sql)
                    .addParameter("codigo", codigo)
                    .executeAndFetchFirst(TipoFuncionarioEntity.class);
            return Optional.ofNullable(entity).map(this::toDomain);
        }
    }

    private TipoFuncionario toDomain(TipoFuncionarioEntity entity) {
        TipoFuncionario tipo = new TipoFuncionario();
        tipo.setId(entity.getId());
        tipo.setCodigo(entity.getCodigo());
        tipo.setDescripcion(entity.getDescripcion());
        tipo.setActivo(entity.getActivo());
        return tipo;
    }
}