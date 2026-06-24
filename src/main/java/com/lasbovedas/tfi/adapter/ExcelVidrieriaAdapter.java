package com.lasbovedas.tfi.adapter;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

/**
 * Adapter concreto que envuelve ExcelVidrieriaParser (legacy) y traduce
 * su salida cruda (Map sin tipar, con deteccion de prefijo y parseo de
 * precio propios) al tipo unificado ProductoCatalogo.
 *
 * Este es el adaptador con mas trabajo de traduccion, porque el parser
 * legacy que envuelve es el que menos se parece al contrato destino
 * (dict crudo vs. objeto unificado) -- es justamente el caso real que
 * motivo este patron en el sistema original.
 */
@Component
public class ExcelVidrieriaAdapter implements CatalogoImportador {

    private final ExcelVidrieriaParser parserLegacy;

    public ExcelVidrieriaAdapter() {
        this.parserLegacy = new ExcelVidrieriaParser();
    }

    @Override
    public List<ProductoCatalogo> importar(byte[] archivoBytes) {
        List<Map<String, Object>> resultadoLegacy = parserLegacy.parseExcelVidrieria(archivoBytes);

        return resultadoLegacy.stream()
                .map(this::traducir)
                .toList();
    }

    private ProductoCatalogo traducir(Map<String, Object> filaCruda) {
        String codigo = (String) filaCruda.get("codigo");
        String nombre = (String) filaCruda.get("nombre");
        String precioRaw = (String) filaCruda.get("precio_raw");

        BigDecimal precio = parserLegacy.parsePrecioVidrieria(precioRaw);
        String tipoPieza = parserLegacy.detectarTipoPorPrefijo(codigo);

        return new ProductoCatalogo(nombre, precio, tipoPieza);
    }
}
