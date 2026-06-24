package com.lasbovedas.tfi.strategy;

import java.math.BigDecimal;
import java.util.List;

/**
 * Strategy del patron Strategy (GOF, categoria comportamiento).
 *
 * Declara el contrato comun que debe cumplir cualquier proveedor externo
 * de busqueda de productos. El metodo parsePrecio() es "default": contiene
 * la logica de parseo comun (separador decimal, simbolo de moneda) que en
 * el sistema original (FastAPI/Python) estaba duplicada de forma casi
 * identica en tres archivos distintos (distruomar.py, multirepuestos.py,
 * excel_vidrieria.py). Las implementaciones concretas solo sobreescriben
 * parsePrecio() si necesitan una variante puntual (ej. manejo de fechas
 * entre parentesis), reutilizando el resto de la logica base.
 */
public interface ProveedorStrategy {

    String getProveedorId();

    List<ProductoProveedor> buscar(String query, String marca, String rubro);

    /**
     * Logica comun de parseo de precios. Convierte un string crudo
     * (ej. "$ 12.345,67" o "12345.67") a BigDecimal, removiendo
     * separadores de miles y normalizando el separador decimal.
     *
     * Las estrategias concretas pueden sobreescribir este metodo
     * cuando necesiten una variante especifica, pero deben reutilizar
     * esta logica base en lugar de reimplementarla desde cero.
     */
    default BigDecimal parsePrecio(String raw) {
        if (raw == null || raw.isBlank()) {
            return BigDecimal.ZERO;
        }
        String limpio = raw
                .replaceAll("[^0-9.,]", "")
                .trim();

        if (limpio.contains(",") && limpio.contains(".")) {
            // Formato "1.234,56" -> punto es separador de miles, coma es decimal
            limpio = limpio.replace(".", "").replace(",", ".");
        } else if (limpio.contains(",")) {
            // Formato "1234,56" -> coma es decimal
            limpio = limpio.replace(",", ".");
        }

        if (limpio.isBlank()) {
            return BigDecimal.ZERO;
        }

        return new BigDecimal(limpio);
    }
}
