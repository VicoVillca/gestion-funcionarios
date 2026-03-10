package com.example.gestion_funcionarios.infrastructure.config;

import com.example.gestion_funcionarios.application.service.ITipoFuncionarioApplicationService;
import com.example.gestion_funcionarios.application_services.TipoFuncionarioApplicationServiceImpl;
import com.example.gestion_funcionarios.domain.repository.ITipoFuncionarioRepository;
import com.example.gestion_funcionarios.domain.service.ITipoFuncionarioService;
import com.example.gestion_funcionarios.domain_services.repositories.TipoFuncionarioRepositoryImpl;
import com.example.gestion_funcionarios.domain_services.service.TipoFuncionarioServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class AppConfig {

    @Bean
    public ITipoFuncionarioRepository tipoFuncionarioRepository(DataSource dataSource) {
        return new TipoFuncionarioRepositoryImpl(dataSource);
    }

    @Bean
    public ITipoFuncionarioService tipoFuncionarioService(ITipoFuncionarioRepository repository) {
        return new TipoFuncionarioServiceImpl(repository);
    }

    @Bean
    public ITipoFuncionarioApplicationService tipoFuncionarioApplicationService(ITipoFuncionarioService service) {
        return new TipoFuncionarioApplicationServiceImpl(service);
    }
}