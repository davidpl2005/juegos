package com.tienda.videojuegos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tienda.videojuegos.model.Videojuego;
import com.tienda.videojuegos.service.VideojuegoService;
import jakarta.servlet.http.HttpSession;
import java.util.Map;

@Controller
public class TiendaController {
    @Autowired
    private VideojuegoService service;

    @GetMapping({ "/", "/tienda" })
    public String home(Model model, HttpSession session) {
        model.addAttribute("juegos", service.obtenerTodos());
        model.addAttribute("cartCount", getCartCount(session));
        return "tienda";
    }

    @GetMapping("/juego/{id}")
    public String detalle(@PathVariable Long id, Model model, HttpSession session) {
        Videojuego juego = service.obtenerPorId(id);
        if (juego == null)
            return "redirect:/tienda";
        model.addAttribute("juego", juego);
        model.addAttribute("cartCount", getCartCount(session));
        return "detalle";
    }

    @SuppressWarnings("unchecked")
    private int getCartCount(HttpSession session) {
        Map<Long, Integer> cantidades = (Map<Long, Integer>) session.getAttribute("cantidades");
        if (cantidades == null)
            return 0;
        return cantidades.values().stream().mapToInt(Integer::intValue).sum();
    }
}