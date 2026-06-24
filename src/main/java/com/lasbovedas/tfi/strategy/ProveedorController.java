package com.lasbovedas.tfi.strategy;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Expone el endpoint REST que demuestra el patron Strategy.
 *
 * GET /api/proveedores/buscar?q=...&marca=...&rubro=...
 *   -> delega en BuscadorProveedores, que a su vez itera sobre todas
 *      las ProveedorStrategy registradas (Distruomar, Multirepuestos)
 *      sin conocer sus implementaciones concretas.
 *
 * GET /api/proveedores/registrados
 *   -> lista los proveedores actualmente registrados, para verificar
 *      en Postman que agregar uno nuevo no requiere tocar este controller
 *      ni BuscadorProveedores -- solo crear una clase @Component nueva.
 */
@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    private final BuscadorProveedores buscadorProveedores;

    public ProveedorController(BuscadorProveedores buscadorProveedores) {
        this.buscadorProveedores = buscadorProveedores;
    }

    @GetMapping("/buscar")
    public List<ProductoProveedorResponse> buscar(
            @RequestParam String q,
            @RequestParam(required = false, defaultValue = "") String marca,
            @RequestParam(required = false, defaultValue = "") String rubro) {

        return buscadorProveedores.buscarEnTodos(q, marca, rubro).stream()
                .map(ProductoProveedorResponse::from)
                .toList();
    }

    @GetMapping("/registrados")
    public List<String> proveedoresRegistrados() {
        return buscadorProveedores.listarProveedoresRegistrados();
    }

    public record ProductoProveedorResponse(
            String proveedorId, String codigo, String descripcion,
            BigDecimal precio, String marca) {

        static ProductoProveedorResponse from(ProductoProveedor p) {
            return new ProductoProveedorResponse(
                    p.getProveedorId(), p.getCodigo(), p.getDescripcion(),
                    p.getPrecio(), p.getMarca());
        }
    }
}
