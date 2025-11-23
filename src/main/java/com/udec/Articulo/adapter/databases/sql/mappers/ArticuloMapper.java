package com.udec.Articulo.adapter.databases.sql.mappers;

import com.udec.Articulo.adapter.databases.sql.entity.ArticuloEntity;
import com.udec.Articulo.core.domain.Articulo;
import org.springframework.stereotype.Component;

@Component
public class ArticuloMapper {

    public ArticuloEntity toEntity(Articulo articulo) {
        ArticuloEntity e = new ArticuloEntity();
        e.setMarca(articulo.getMarca());
        e.setPrecioVenta(articulo.getPrecioVenta());
        e.setPrecioCompra(articulo.getPrecioCompra());
        e.setIva(articulo.getIva());
        e.setModelo(articulo.getModelo());
        e.setProveedor(articulo.getProveedor());
        e.setTienda(articulo.getTienda());
        e.setCantidad(articulo.getCantidad());
        e.setDescripcion(articulo.getDescripcion());
        e.setCategoria(articulo.getCategoria());
        return e;
    }

    public Articulo toDomain(ArticuloEntity e) {
        return new Articulo(
                e.getMarca(),
                e.getPrecioVenta(),
                e.getPrecioCompra(),
                e.getIva(),
                e.getModelo(),
                e.getProveedor(),
                e.getTienda(),
                e.getCantidad(),
                e.getDescripcion(),
                e.getCategoria()
        );
    }
}
