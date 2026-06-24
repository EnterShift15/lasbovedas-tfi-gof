package com.lasbovedas.tfi.adapter;

import java.io.IOException;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * Expone los endpoints REST que demuestran el patron Adapter.
 *
 * El cliente (este controller) solo conoce CatalogoImportador. Segun
 * el tipo de catalogo recibido, elige el adapter correspondiente, pero
 * en ambos casos el resultado es siempre List<ProductoCatalogo> --
 * sin importar que tan distinto sea el parser legacy detras de cada uno.
 *
 *  - POST /api/catalogo/importar/proveedor  -> usa ExcelProveedorAdapter
 *  - POST /api/catalogo/importar/vidrieria  -> usa ExcelVidrieriaAdapter
 */
@RestController
@RequestMapping("/api/catalogo")
public class CatalogoController {

    private final CatalogoImportador proveedorAdapter;
    private final CatalogoImportador vidrieriaAdapter;

    public CatalogoController(ExcelProveedorAdapter proveedorAdapter,
                               ExcelVidrieriaAdapter vidrieriaAdapter) {
        this.proveedorAdapter = proveedorAdapter;
        this.vidrieriaAdapter = vidrieriaAdapter;
    }

    @PostMapping("/importar/proveedor")
    public List<ProductoCatalogoResponse> importarProveedor(
            @RequestParam("archivo") MultipartFile archivo) throws IOException {
        return importarCon(proveedorAdapter, archivo);
    }

    @PostMapping("/importar/vidrieria")
    public List<ProductoCatalogoResponse> importarVidrieria(
            @RequestParam("archivo") MultipartFile archivo) throws IOException {
        return importarCon(vidrieriaAdapter, archivo);
    }

    private List<ProductoCatalogoResponse> importarCon(CatalogoImportador importador,
                                                         MultipartFile archivo) throws IOException {
        // El controller invoca siempre el mismo metodo importar(byte[]),
        // sin importar cual de los dos adapters recibio.
        List<ProductoCatalogo> productos = importador.importar(archivo.getBytes());
        return productos.stream().map(ProductoCatalogoResponse::from).toList();
    }

    public record ProductoCatalogoResponse(String nombre, java.math.BigDecimal precio, String tipoPieza) {
        static ProductoCatalogoResponse from(ProductoCatalogo p) {
            return new ProductoCatalogoResponse(p.getNombre(), p.getPrecio(), p.getTipoPieza());
        }
    }
}
