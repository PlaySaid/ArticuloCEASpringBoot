package com.udec.Articulo.adapter.databases.sql.adapter;

import com.udec.Articulo.adapter.databases.sql.mappers.ArticuloMapper;
import com.udec.Articulo.adapter.databases.sql.repository.ArticuloJpaRepository;
import com.udec.Articulo.core.domain.Articulo;
import com.udec.Articulo.core.port.out.ArticuloRepositoryPort;

import java.util.List;
import java.util.Optional;

public class ArticuloRepositoryMySQL implements ArticuloRepositoryPort {

    private final ArticuloJpaRepository jpa;
    private final ArticuloMapper mapper;

    public ArticuloRepositoryMySQL(ArticuloJpaRepository jpa, ArticuloMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public Articulo save(Articulo articulo) {
        return mapper.toDomain(jpa.save(mapper.toEntity(articulo)));
    }

    @Override
    public Optional<Articulo> findById(Long id) {
        return jpa.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Articulo> findAll() {
        return jpa.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Articulo update(Long id, Articulo articulo) {
        return save(articulo);
    }

    @Override
    public void delete(Long id) {
        jpa.deleteById(id);
    }
}
