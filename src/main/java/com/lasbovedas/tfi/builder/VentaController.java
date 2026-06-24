package com.lasbovedas.tfi.builder;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.web.bind.annotation.*;

/**
 * Expone los endpoints REST que demuestran el patron Builder.
 *
 * Dos endpoints, simulando los dos puntos de creacion de Venta que
 * existian en el sistema original:
 *  - POST /api/ventas             -> equivalente a crear_venta() (multi-item)
 *  - POST /api/ventas/desde-turno -> equivalente a completar_turno()
 *
 * Ambos usan VentaBuilder, por lo que ambos terminan con numeroComprobante,
 * items y precioFinal siempre presentes -- el bug que existia cuando
 * completar_turno() armaba el documento "a mano" queda resuelto de raiz.
 */
@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    // Almacenamiento en memoria (no se requiere DB persistente segun la consigna).
    private final List<Venta> ventas = new ArrayList<>();
    private static final AtomicInteger ID_GEN = new AtomicInteger(1);
    private final java.util.Map<Integer, Venta> ventasPorId = new ConcurrentHashMap<>();

    @PostMapping
    public VentaResponse crearVenta(@RequestBody CrearVentaRequest request) {
        List<ItemVenta> items = request.items().stream()
                .map(i -> new ItemVenta(i.productoId(), i.descripcion(), i.cantidad(), i.precioUnitario()))
                .toList();

        BigDecimal total = items.stream()
                .map(ItemVenta::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Venta venta = new VentaBuilder()
                .conEmpleado(request.empleadoId(), request.empleadoNombre())
                .conCliente(request.clienteId(), request.clienteNombre())
                .conVehiculo(request.vehiculoId())
                .conItems(items)
                .conPrecio(total)
                .conNotas(request.notas())
                .build();

        ventas.add(venta);
        return VentaResponse.from(venta);
    }

    /**
     * Simula completar_turno(): antes, este endpoint armaba el dict de Venta
     * a mano y se olvidaba de numeroComprobante/items/total. Ahora usa el
     * mismo VentaBuilder que crearVenta(), por lo que esos campos quedan
     * siempre garantizados.
     */
    @PostMapping("/desde-turno")
    public VentaResponse completarTurno(@RequestBody CompletarTurnoRequest request) {
        ItemVenta itemServicio = new ItemVenta(
                null,
                request.tipoServicio(),
                1,
                request.precioFinal()
        );

        Venta venta = new VentaBuilder()
                .conEmpleado(request.empleadoId(), request.empleadoNombre())
                .conCliente(request.clienteId(), request.clienteNombre())
                .conVehiculo(request.vehiculoId())
                .conItems(List.of(itemServicio))
                .conPrecio(request.precioFinal())
                .conNotas(request.notasVenta())
                .build();

        ventas.add(venta);
        return VentaResponse.from(venta);
    }

    @GetMapping
    public List<VentaResponse> listarVentas() {
        return ventas.stream().map(VentaResponse::from).toList();
    }

    // ---- DTOs de request/response ----

    public record ItemRequest(String productoId, String descripcion, int cantidad, BigDecimal precioUnitario) {}

    public record CrearVentaRequest(
            String empleadoId, String empleadoNombre,
            String clienteId, String clienteNombre,
            String vehiculoId, List<ItemRequest> items, String notas) {}

    public record CompletarTurnoRequest(
            String empleadoId, String empleadoNombre,
            String clienteId, String clienteNombre,
            String vehiculoId, String tipoServicio,
            BigDecimal precioFinal, String notasVenta) {}

    public record VentaResponse(
            int numeroComprobante, String clienteNombre, String empleadoNombre,
            BigDecimal precioFinal, int cantidadItems, String fechaVenta) {

        static VentaResponse from(Venta v) {
            return new VentaResponse(
                    v.getNumeroComprobante(),
                    v.getClienteNombre(),
                    v.getEmpleadoNombre(),
                    v.getPrecioFinal(),
                    v.getItems().size(),
                    v.getFechaVenta().toString()
            );
        }
    }
}
