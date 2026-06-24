package com.lasbovedas.tfi.adapter;

import java.math.BigDecimal;

/**
 * Tipo de salida unificado del patron Adapter.
 *
 * Tanto ExcelProveedorAdapter como ExcelVidrieriaAdapter traducen la
 * salida de su parser legacy respectivo a este mismo tipo, sin importar
 * que tan distinto sea el formato original de cada uno.
 */
public class ProductoCatalogo {

    private final String nombre;
    private final BigDecimal precio;
    private final String tipoPieza;

    public ProductoCatalogo(String nombre, BigDecimal precio, String tipoPieza) {
        this.nombre = nombre;
        this.precio = precio;
        this.tipoPieza = tipoPieza;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public String getTipoPieza() {
        return tipoPieza;
    }
}
