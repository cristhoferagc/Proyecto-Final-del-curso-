package com.restaurant.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurant.api.Model.DetallePedido;

public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {

}