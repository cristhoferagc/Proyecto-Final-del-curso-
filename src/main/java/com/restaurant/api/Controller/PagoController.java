package com.restaurant.api.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.api.Model.EstadoPago;
import com.restaurant.api.Model.EstadoPedido;
import com.restaurant.api.Model.Pago;
import com.restaurant.api.Repository.PagoRepository;
import com.restaurant.api.Repository.PedidoRepository;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    // Obtener todos los pagos
    @GetMapping
    public List<Pago> obtenerPagos() {
        return pagoRepository.findAll();
    }

    // Obtener pago por ID
    @GetMapping("/{id}")
    public ResponseEntity<Pago> obtenerPagoPorId(@PathVariable Long id) {

        return pagoRepository.findById(id)
                .map(pago -> ResponseEntity.ok(pago))
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear pago
    @PostMapping
    public ResponseEntity<Pago> crearPago(@RequestBody Pago pago) {

        if (pago.getPedido() == null ||
            pago.getPedido().getId() == null) {

            return ResponseEntity.badRequest().build();
        }

        Long pedidoId = pago.getPedido().getId();

        return pedidoRepository.findById(pedidoId)
                .map(pedido -> {

                    pago.setPedido(pedido);
                    pago.setMonto(pedido.getTotal());
                    pago.setFecha(LocalDateTime.now());
                    pago.setEstado(EstadoPago.PAGADO);

                    Pago nuevoPago = pagoRepository.save(pago);

                    // Marcar pedido como entregado
                    pedido.setEstado(EstadoPedido.ENTREGADO);
                    pedidoRepository.save(pedido);

                    return ResponseEntity
                            .status(HttpStatus.CREATED)
                            .body(nuevoPago);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Cancelar pago
    @PutMapping("/{id}/cancelar")
    public ResponseEntity<Pago> cancelarPago(@PathVariable Long id) {

        return pagoRepository.findById(id)
                .map(pago -> {

                    pago.setEstado(EstadoPago.CANCELADO);

                    return ResponseEntity.ok(
                            pagoRepository.save(pago)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }
}