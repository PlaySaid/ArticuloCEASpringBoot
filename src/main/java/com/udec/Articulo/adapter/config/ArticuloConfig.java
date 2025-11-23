package com.udec.Articulo.adapter.config;

import com.udec.Articulo.adapter.databases.sql.adapter.ArticuloRepositoryMySQL;
import com.udec.Articulo.adapter.databases.sql.mappers.ArticuloMapper;
import com.udec.Articulo.adapter.databases.sql.repository.ArticuloJpaRepository;
import com.udec.Articulo.core.port.in.ArticuloUseCase;
import com.udec.Articulo.core.port.out.ArticuloRepositoryPort;
import com.udec.Articulo.application.service.ArticuloService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ArticuloConfig {

    @Bean
    public ArticuloUseCase articuloUseCase(ArticuloRepositoryPort repositoryPort){
        return new ArticuloService(repositoryPort);
    }

    @Bean
    public ArticuloRepositoryPort articuloRepositoryPort(
            ArticuloJpaRepository jpa,
            ArticuloMapper mapper
    ){
        return new ArticuloRepositoryMySQL(jpa, mapper);
    }
}
