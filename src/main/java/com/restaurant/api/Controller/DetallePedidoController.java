package com.restaurant.api.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.api.Model.DetallePedido;
import com.restaurant.api.Repository.DetallePedidoRepository;
import com.restaurant.api.Repository.PedidoRepository;
import com.restaurant.api.Repository.ProductoRepository;

@RestController
@RequestMapping("/api/detalles-pedido")
public class DetallePedidoController {

    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    // Obtener todos los detalles
    @GetMapping
    public List<DetallePedido> obtenerDetalles() {
        return detallePedidoRepository.findAll();
    }

    // Obtener detalle por ID
    @GetMapping("/{id}")
    public ResponseEntity<DetallePedido> obtenerDetallePorId(@PathVariable Long id) {

        return detallePedidoRepository.findById(id)
                .map(detalle -> ResponseEntity.ok(detalle))
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear detalle
    @PostMapping
    public ResponseEntity<DetallePedido> crearDetalle(
            @RequestBody DetallePedido detalle) {

        if (detalle.getPedido() == null ||
            detalle.getPedido().getId() == null) {

            return ResponseEntity.badRequest().build();
        }

        if (detalle.getProducto() == null ||
            detalle.getProducto().getId() == null) {

            return ResponseEntity.badRequest().build();
        }

        Long pedidoId = detalle.getPedido().getId();
        Long productoId = detalle.getProducto().getId();

        return pedidoRepository.findById(pedidoId)
                .flatMap(pedido ->
                    productoRepository.findById(productoId)
                            .map(producto -> {

                                detalle.setPedido(pedido);
                                detalle.setProducto(producto);

                                detalle.setPrecioUnitario(producto.getPrecio());

                                double subtotal =
                                        producto.getPrecio() * detalle.getCantidad();

                              detalle.setSubtotal(subtotal);

                   DetallePedido detalleGuardado = detallePedidoRepository.save(detalle);

// Actualizar el total del pedido
                   Double totalActual = pedido.getTotal();

                   if (totalActual == null) {
                    totalActual = 0.0;
}

pedido.setTotal(totalActual + subtotal);

pedidoRepository.save(pedido);

return detalleGuardado;
                            })
                )
                .map(detalleGuardado ->
                        ResponseEntity.status(HttpStatus.CREATED)
                                .body(detalleGuardado))
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar detalle
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDetalle(@PathVariable Long id) {

        if (!detallePedidoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        detallePedidoRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}