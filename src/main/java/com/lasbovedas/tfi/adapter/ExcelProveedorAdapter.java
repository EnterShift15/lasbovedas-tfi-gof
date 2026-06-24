package com.lasbovedas.tfi.adapter;

import java.util.List;

import org.springframework.stereotype.Component;

/**
 * Adapter concreto que envuelve ExcelProveedorParser (legacy) y traduce
 * su salida tipada (ProductoProveedorExcel) al tipo unificado ProductoCatalogo,
 * implementando la interfaz CatalogoImportador que espera el cliente.
 */
@Component
public class ExcelProveedorAdapter implements CatalogoImportador {

    private final ExcelProveedorParser parserLegacy;

    public ExcelProveedorAdapter() {
        this.parserLegacy = new ExcelProveedorParser();
    }

    @Override
    public List<ProductoCatalogo> importar(byte[] archivoBytes) {
        List<ExcelProveedorParser.ProductoProveedorExcel> resultadoLegacy =
                parserLegacy.parseExcel(archivoBytes);

        return resultadoLegacy.stream()
                .map(p -> new ProductoCatalogo(p.descripcion(), p.precio(), "PROVEEDOR"))
                .toList();
    }
}
