package com.tienda.videojuegos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tienda.videojuegos.model.Videojuego;

public interface VideojuegoRepository extends JpaRepository<Videojuego, Long> {
    List<Videojuego> findByGenero(String genero);
}