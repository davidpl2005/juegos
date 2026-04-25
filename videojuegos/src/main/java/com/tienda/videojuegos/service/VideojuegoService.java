package com.tienda.videojuegos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tienda.videojuegos.model.Videojuego;
import com.tienda.videojuegos.repository.VideojuegoRepository;

@Service
public class VideojuegoService {
    @Autowired
    private VideojuegoRepository repo;

    public List<Videojuego> obtenerTodos() { return repo.findAll(); }
    public Videojuego obtenerPorId(Long id) { return repo.findById(id).orElse(null); }
}