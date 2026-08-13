package com.restaurant.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurant.api.Model.Pago;

public interface PagoRepository extends JpaRepository<Pago, Long> {

}