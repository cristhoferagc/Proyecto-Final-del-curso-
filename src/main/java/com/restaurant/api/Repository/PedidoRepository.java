package com.restaurant.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurant.api.Model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}