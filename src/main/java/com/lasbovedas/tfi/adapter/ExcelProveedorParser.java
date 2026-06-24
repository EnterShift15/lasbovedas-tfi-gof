package com.lasbovedas.tfi.adapter;

import java.math.BigDecimal;
import java.util.List;

/**
 * Adaptee del patron Adapter -- codigo "legacy" sin modificar.
 *
 * Equivalente a excel.py:8-46 (parse_excel) en el sistema original.
 * Devuelve su propio tipo (ProductoProveedorExcel), tipado pero
 * incompatible con ProductoCatalogo. Esta clase no sabe que existe
 * CatalogoImportador ni ProductoCatalogo -- es codigo independiente
 * que el Adapter envuelve sin tocarlo.
 */
public class ExcelProveedorParser {

    /**
     * Simula el parseo de un archivo Excel de proveedores.
     * En el sistema real, esto leeria filas con Apache POI; aqui se
     * simula con datos en memoria para la demostracion del patron.
     */
    public List<ProductoProveedorExcel> parseExcel(byte[] archivoBytes) {
        return List.of(
                new ProductoProveedorExcel("PB-100", "Parabrisas Toyota Hilux", new BigDecimal("52000.00")),
                new ProductoProveedorExcel("PB-101", "Parabrisas Ford Ranger", new BigDecimal("48500.00"))
        );
    }

    /**
     * Tipo de salida propio de este parser -- tipado, pero distinto
     * al de ExcelVidrieriaParser (que devuelve un Map crudo).
     */
    public record ProductoProveedorExcel(String codigo, String descripcion, BigDecimal precio) {}
}
