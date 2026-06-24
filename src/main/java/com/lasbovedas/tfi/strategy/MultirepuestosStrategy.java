package com.lasbovedas.tfi.strategy;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Component;

/**
 * Estrategia concreta para el proveedor Multirepuestos.
 *
 * Equivalente a multirepuestos.py:165-219 en el sistema original.
 * Sobreescribe parsePrecio() para remover anotaciones de fecha entre
 * parentesis que el sitio de Multirepuestos agrega junto al precio
 * (ej. "12.345,67 (act. 10/06)"), algo que en Python se resolvia con
 * un re.sub() particular antes de delegar al parseo comun.
 */
@Component
public class MultirepuestosStrategy implements ProveedorStrategy {

    @Override
    public String getProveedorId() {
        return "multirepuestos";
    }

    @Override
    public List<ProductoProveedor> buscar(String query, String marca, String rubro) {
        return List.of(
                new ProductoProveedor(
                        getProveedorId(),
                        "MR-VID-101",
                        "Vidrio puerta " + marca + " - " + rubro,
                        parsePrecio("22.300,00 (act. 10/06)"),
                        marca
                ),
                new ProductoProveedor(
                        getProveedorId(),
                        "MR-VID-102",
                        "Burlete " + marca,
                        parsePrecio("5.890,25"),
                        marca
                )
        );
    }

    @Override
    public BigDecimal parsePrecio(String raw) {
        if (raw == null) {
            return BigDecimal.ZERO;
        }
        // Quita anotaciones de fecha tipo "(act. 10/06)" antes de delegar
        // a la logica comun de la interfaz.
        String sinFecha = raw.replaceAll("\\(.*?\\)", "").trim();
        return ProveedorStrategy.super.parsePrecio(sinFecha);
    }
}
