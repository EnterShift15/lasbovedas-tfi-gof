package com.lasbovedas.tfi.builder;

import java.math.BigDecimal;

/**
 * Representa un item dentro de una Venta (producto o servicio vendido).
 * Parte del producto final que construye VentaBuilder.
 */
public class ItemVenta {

    private final String productoId;
    private final String descripcion;
    private final int cantidad;
    private final BigDecimal precioUnitario;

    public ItemVenta(String productoId, String descripcion, int cantidad, BigDecimal precioUnitario) {
        this.productoId = productoId;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getProductoId() {
        return productoId;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public BigDecimal getSubtotal() {
        return precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }
}
