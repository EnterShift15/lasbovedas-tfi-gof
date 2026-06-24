package com.lasbovedas.tfi.strategy;

import java.math.BigDecimal;

/**
 * Modelo unificado de un producto encontrado en un proveedor externo.
 * Es el tipo de retorno comun que devuelven todas las implementaciones
 * de ProveedorStrategy, sin importar el formato original de cada proveedor.
 */
public class ProductoProveedor {

    private final String proveedorId;
    private final String codigo;
    private final String descripcion;
    private final BigDecimal precio;
    private final String marca;

    public ProductoProveedor(String proveedorId, String codigo, String descripcion,
                              BigDecimal precio, String marca) {
        this.proveedorId = proveedorId;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precio = precio;
        this.marca = marca;
    }

    public String getProveedorId() {
        return proveedorId;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public String getMarca() {
        return marca;
    }
}
