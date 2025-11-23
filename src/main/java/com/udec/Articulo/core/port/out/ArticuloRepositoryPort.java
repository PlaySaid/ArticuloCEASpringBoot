package com.udec.Articulo.core.port.out;

import com.udec.Articulo.core.domain.Articulo;

import java.util.List;
import java.util.Optional;

public interface ArticuloRepositoryPort {

    Articulo save(Articulo articulo);
    Optional<Articulo> findById(Long id);
    List<Articulo> findAll();
    Articulo update(Long id, Articulo articulo);
    void delete(Long id);


}