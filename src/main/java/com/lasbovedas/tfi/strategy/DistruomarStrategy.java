package com.lasbovedas.tfi.strategy;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Component;

/**
 * Estrategia concreta para el proveedor Distruomar.
 *
 * Equivalente a distruomar.py:71-140 en el sistema original. Sobreescribe
 * parsePrecio() solo para la rama particular que tenia ese proveedor
 * (precios con "." como separador decimal plano, sin separador de miles),
 * delegando el resto de los casos a la logica base de la interfaz.
 *
 * Al estar anotada con @Component, Spring la inyecta automaticamente
 * en la lista de estrategias que recibe BuscadorProveedores -- agregar
 * un proveedor nuevo es tan simple como crear una clase como esta.
 */
@Component
public class DistruomarStrategy implements ProveedorStrategy {

    @Override
    public String getProveedorId() {
        return "distruomar";
    }

    @Override
    public List<ProductoProveedor> buscar(String query, String marca, String rubro) {
        // Simulacion en memoria del resultado de busqueda (no se requiere
        // scraping real ni DB persistente para la demostracion del patron).
        return List.of(
                new ProductoProveedor(
                        getProveedorId(),
                        "DIS-PB-001",
                        "Parabrisas " + marca + " (" + query + ")",
                        parsePrecio("45.500.00"),
                        marca
                ),
                new ProductoProveedor(
                        getProveedorId(),
                        "DIS-PB-002",
                        "Luneta trasera " + marca,
                        parsePrecio("38900.50"),
                        marca
                )
        );
    }

    @Override
    public BigDecimal parsePrecio(String raw) {
        // Caso especial: Distruomar usa "." como separador decimal plano,
        // sin separador de miles (ej. "45500.00"). La logica base de la
        // interfaz asume "." como separador de miles cuando hay coma y punto,
        // asi que aqui se normaliza antes de delegar.
        if (raw != null && raw.matches("\\d+\\.\\d{2}")) {
            return new BigDecimal(raw);
        }
        return ProveedorStrategy.super.parsePrecio(raw);
    }
}
