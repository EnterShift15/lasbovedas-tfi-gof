package com.lasbovedas.tfi.builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Builder concreto del patron Builder (GOF, categoria creacional).
 *
 * Encapsula la construccion paso a paso de una Venta mediante metodos
 * fluidos que retornan "this", permitiendo encadenarlos. build() centraliza
 * la validacion de campos obligatorios antes de crear el objeto final,
 * evitando que se persista una Venta incompleta.
 *
 * Tanto VentaController como TurnoController (en el sistema real) usarian
 * este mismo builder, lo que garantiza que ninguno de los dos "se olvide"
 * de setear numeroComprobante, items o precioFinal -- que es exactamente
 * el bug que existia en el sistema original cuando cada router armaba
 * el documento de venta de forma manual e independiente.
 */
public class VentaBuilder {

    // Simula la numeracion correlativa de comprobantes (en memoria, sin DB).
    private static final AtomicInteger CORRELATIVO = new AtomicInteger(1);

    private String empleadoId;
    private String empleadoNombre;
    private String clienteId;
    private String clienteNombre;
    private String vehiculoId;
    private List<ItemVenta> items;
    private BigDecimal precioFinal;
    private String notas;

    public VentaBuilder conEmpleado(String id, String nombre) {
        this.empleadoId = id;
        this.empleadoNombre = nombre;
        return this;
    }

    public VentaBuilder conCliente(String id, String nombre) {
        this.clienteId = id;
        this.clienteNombre = nombre;
        return this;
    }

    public VentaBuilder conVehiculo(String vehiculoId) {
        this.vehiculoId = vehiculoId;
        return this;
    }

    public VentaBuilder conItems(List<ItemVenta> items) {
        this.items = items;
        return this;
    }

    public VentaBuilder conPrecio(BigDecimal precioFinal) {
        this.precioFinal = precioFinal;
        return this;
    }

    public VentaBuilder conNotas(String notas) {
        this.notas = notas;
        return this;
    }

    /**
     * Construye la Venta final, validando que los campos obligatorios
     * esten presentes. Si falta alguno, lanza IllegalStateException
     * en lugar de permitir que se persista un objeto incompleto.
     *
     * Esta validacion es el punto exacto que resuelve el bug original:
     * antes, una venta podia quedar sin numeroComprobante o sin items
     * porque no habia un paso obligatorio que lo verificara.
     */
    public Venta build() {
        if (clienteId == null || clienteNombre == null) {
            throw new IllegalStateException("La venta requiere un cliente asociado");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalStateException("La venta requiere al menos un item");
        }
        if (precioFinal == null) {
            throw new IllegalStateException("La venta requiere un precio final");
        }

        int numeroComprobante = CORRELATIVO.getAndIncrement();

        return new Venta(
                empleadoId,
                empleadoNombre,
                clienteId,
                clienteNombre,
                vehiculoId,
                items,
                numeroComprobante,
                precioFinal,
                Instant.now(),
                notas
        );
    }
}
