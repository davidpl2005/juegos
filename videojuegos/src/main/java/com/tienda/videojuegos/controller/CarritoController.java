package com.tienda.videojuegos.controller;

import com.tienda.videojuegos.model.Videojuego;
import com.tienda.videojuegos.service.VideojuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.*;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    @Autowired
    private VideojuegoService service;

    @GetMapping
    public String verCarrito(HttpSession session, Model model) {
        List<Videojuego> carrito = obtenerCarrito(session);
        double total = carrito.stream().mapToDouble(Videojuego::getPrecio).sum();
        model.addAttribute("carrito", carrito);
        model.addAttribute("total", total);
        return "carrito";
    }

    @PostMapping("/agregar/{id}")
    public String agregar(@PathVariable Long id, HttpSession session) {
        Videojuego juego = service.obtenerPorId(id);
        if (juego != null) obtenerCarrito(session).add(juego);
        return "redirect:/carrito";
    }

    @PostMapping("/eliminar/{index}")
    public String eliminar(@PathVariable int index, HttpSession session) {
        List<Videojuego> carrito = obtenerCarrito(session);
        if (index >= 0 && index < carrito.size()) carrito.remove(index);
        return "redirect:/carrito";
    }

    @PostMapping("/comprar")
    public String comprar(HttpSession session, Model model) {
        List<Videojuego> carrito = obtenerCarrito(session);
        double total = carrito.stream().mapToDouble(Videojuego::getPrecio).sum();
        model.addAttribute("total", total);
        model.addAttribute("cantidad", carrito.size());
        session.removeAttribute("carrito");
        return "confirmacion";
    }

    @SuppressWarnings("unchecked")
    private List<Videojuego> obtenerCarrito(HttpSession session) {
        List<Videojuego> carrito = (List<Videojuego>) session.getAttribute("carrito");
        if (carrito == null) {
            carrito = new ArrayList<>();
            session.setAttribute("carrito", carrito);
        }
        return carrito;
    }
}