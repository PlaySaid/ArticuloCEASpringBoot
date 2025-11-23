package com.udec.Articulo.application.service;

import com.udec.Articulo.core.domain.Articulo;
import com.udec.Articulo.core.port.in.ArticuloUseCase;
import com.udec.Articulo.core.port.out.ArticuloRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticuloService implements ArticuloUseCase {

    private final ArticuloRepositoryPort repository;

    public ArticuloService(ArticuloRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Articulo crear(Articulo articulo) {
        return repository.save(articulo);
    }

    @Override
    public Articulo obtenerPorId(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public List<Articulo> listar() {
        return repository.findAll();
    }

    @Override
    public Articulo actualizar(Long id, Articulo articulo) {
        return repository.update(id, articulo);
    }

    @Override
    public void eliminar(Long id) {
        repository.delete(id);
    }
}
