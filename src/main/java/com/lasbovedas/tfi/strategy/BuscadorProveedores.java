package com.lasbovedas.tfi.strategy;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Context del patron Strategy.
 *
 * Spring inyecta automaticamente TODAS las clases que implementan
 * ProveedorStrategy y esten anotadas con @Component (ver Distruomar
 * y MultirepuestosStrategy). BuscadorProveedores no conoce ninguna
 * implementacion concreta -- solo itera sobre la lista.
 *
 * Esto es exactamente lo que resuelve el problema original: en el
 * sistema Python, agregar un proveedor nuevo exigia modificar
 * buscar_proveedores() para crear su tarea y agregarlo a una lista
 * hardcodeada. Aqui, agregar un proveedor nuevo (ej. Repuestosarg)
 * es crear una clase @Component que implemente ProveedorStrategy --
 * esta clase no se modifica.
 */
@Service
public class BuscadorProveedores {

    private final List<ProveedorStrategy> estrategias;

    @Autowired
    public BuscadorProveedores(List<ProveedorStrategy> estrategias) {
        this.estrategias = estrategias;
    }

    /**
     * Ejecuta la busqueda en todos los proveedores registrados en paralelo
     * (equivalente al asyncio.gather() del sistema original) y agrega
     * los resultados en una sola lista.
     */
    public List<ProductoProveedor> buscarEnTodos(String query, String marca, String rubro) {
        List<CompletableFuture<List<ProductoProveedor>>> futures = estrategias.stream()
                .map(estrategia -> CompletableFuture.supplyAsync(
                        () -> estrategia.buscar(query, marca, rubro)))
                .toList();

        List<ProductoProveedor> resultados = new ArrayList<>();
        for (CompletableFuture<List<ProductoProveedor>> future : futures) {
            resultados.addAll(future.join());
        }
        return resultados;
    }

    public List<String> listarProveedoresRegistrados() {
        return estrategias.stream().map(ProveedorStrategy::getProveedorId).toList();
    }
}
