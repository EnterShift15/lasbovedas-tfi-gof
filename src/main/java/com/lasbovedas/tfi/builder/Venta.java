package com.lasbovedas.tfi.builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

/**
 * Producto final del patron Builder.
 *
 * Representa una venta completa del sistema Las Bovedas. Es inmutable:
 * una vez construida por VentaBuilder no puede modificarse, garantizando
 * que todos los campos obligatorios (en especial numeroComprobante)
 * estuvieron presentes en el momento de la construccion.
 *
 * Problema real que resuelve este patron: en el sistema original (FastAPI/Python),
 * el equivalente a esta clase se construia "a mano" en dos lugares distintos
 * (crear_venta() y completar_turno()), y ese segundo lugar omitia numeroComprobante,
 * items y total. VentaBuilder centraliza la construccion y evita que eso vuelva a pasar.
 */
public class Venta {

    private final String empleadoId;
    private final String empleadoNombre;
    private final String clienteId;
    private final String clienteNombre;
    private final String vehiculoId;
    private final List<ItemVenta> items;
    private final int numeroComprobante;
    private final BigDecimal precioFinal;
    private final Instant fechaVenta;
    private final String notas;

    Venta(String empleadoId, String empleadoNombre, String clienteId, String clienteNombre,
          String vehiculoId, List<ItemVenta> items, int numeroComprobante,
          BigDecimal precioFinal, Instant fechaVenta, String notas) {
        this.empleadoId = empleadoId;
        this.empleadoNombre = empleadoNombre;
        this.clienteId = clienteId;
        this.clienteNombre = clienteNombre;
        this.vehiculoId = vehiculoId;
        this.items = items;
        this.numeroComprobante = numeroComprobante;
        this.precioFinal = precioFinal;
        this.fechaVenta = fechaVenta;
        this.notas = notas;
    }

    public String getEmpleadoId() {
        return empleadoId;
    }

    public String getEmpleadoNombre() {
        return empleadoNombre;
    }

    public String getClienteId() {
        return clienteId;
    }

    public String getClienteNombre() {
        return clienteNombre;
    }

    public String getVehiculoId() {
        return vehiculoId;
    }

    public List<ItemVenta> getItems() {
        return items;
    }

    public int getNumeroComprobante() {
        return numeroComprobante;
    }

    public BigDecimal getPrecioFinal() {
        return precioFinal;
    }

    public Instant getFechaVenta() {
        return fechaVenta;
    }

    public String getNotas() {
        return notas;
    }
}
