package com.udec.Articulo.adapter.databases.sql.dto;

import com.udec.Articulo.core.domain.Articulo;

public class ArticuloDTO {
    public String marca;
    public double precioVenta;
    public double precioCompra;
    public double iva;
    public String modelo;
    public String proveedor;
    public String tienda;
    public int cantidad;
    public String descripcion;
    public String categoria;

    public Articulo toDomain() {
        return new Articulo(
                this.marca,
                this.precioVenta,
                this.precioCompra,
                this.iva,
                this.modelo,
                this.proveedor,
                this.tienda,
                this.cantidad,
                this.descripcion,
                this.categoria
        );
    }
}
