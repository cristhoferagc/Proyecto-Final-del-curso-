package com.restaurant.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurant.api.Model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}