package com.lasbovedas.tfi.adapter;

import java.util.List;

/**
 * Target del patron Adapter (GOF, categoria estructural).
 *
 * Es la interfaz que el cliente (CatalogoController) espera usar.
 * No le importa que parser hay detras: solo conoce este contrato.
 */
public interface CatalogoImportador {

    List<ProductoCatalogo> importar(byte[] archivoBytes);
}
