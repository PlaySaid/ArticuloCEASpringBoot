package com.udec.Articulo.core.port.in;

import com.udec.Articulo.core.domain.Articulo;

import java.util.List;

public interface ArticuloUseCase {

    Articulo crear(Articulo articulo);
    Articulo obtenerPorId(Long id);
    List<Articulo> listar();
    Articulo actualizar(Long id, Articulo articulo);
    void eliminar(Long id);
}
