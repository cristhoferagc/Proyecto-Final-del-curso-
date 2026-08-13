package com.restaurant.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurant.api.Model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}