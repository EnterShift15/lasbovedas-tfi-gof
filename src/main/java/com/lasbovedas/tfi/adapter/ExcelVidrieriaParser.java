package com.lasbovedas.tfi.adapter;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Adaptee del patron Adapter -- codigo "legacy" sin modificar.
 *
 * Equivalente a excel_vidrieria.py:43-83 (parse_excel_vidrieria) en el
 * sistema original. A diferencia de ExcelProveedorParser, devuelve
 * dicts crudos (aqui representados como Map), sin validacion tipada.
 * Tambien conserva la deteccion de tipo de vidrio por prefijo de codigo,
 * hardcodeada igual que en el Python original.
 */
public class ExcelVidrieriaParser {

    private static final Map<String, String> PREFIJOS = Map.of(
            "PSL", "PARABRISAS",
            "PDI", "PUERTA",
            "LTA", "LUNETA"
    );

    /**
     * Simula el parseo de un archivo Excel de catalogo de vidrieria.
     * Devuelve Map crudo, igual que el dict sin tipar del Python original.
     */
    public List<Map<String, Object>> parseExcelVidrieria(byte[] archivoBytes) {
        return List.of(
                Map.of("codigo", "PSL-200", "nombre", "Parabrisas laminado 4mm", "precio_raw", "61.200,00"),
                Map.of("codigo", "LTA-301", "nombre", "Luneta termica", "precio_raw", "35.450,50")
        );
    }

    public String detectarTipoPorPrefijo(String codigo) {
        for (Map.Entry<String, String> entry : PREFIJOS.entrySet()) {
            if (codigo.startsWith(entry.getKey())) {
                return entry.getValue();
            }
        }
        return "DESCONOCIDO";
    }

    /**
     * Parseo de precio propio de este parser legacy -- es la tercera
     * variante de _parse_precio que existia en el sistema Python
     * (junto a la de Distruomar y Multirepuestos en el paquete strategy).
     */
    public BigDecimal parsePrecioVidrieria(String raw) {
        String limpio = raw.replace(".", "").replace(",", ".");
        return new BigDecimal(limpio);
    }
}
