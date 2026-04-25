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
        Map<Long, Integer> cantidades = obtenerCantidades(session);
        List<Videojuego> juegosUnicos = new ArrayList<>();
        double total = 0;
        int totalItems = 0;

        for (Map.Entry<Long, Integer> entry : cantidades.entrySet()) {
            Videojuego juego = service.obtenerPorId(entry.getKey());
            if (juego != null) {
                juegosUnicos.add(juego);
                total += juego.getPrecio() * entry.getValue();
                totalItems += entry.getValue();
            }
        }

        model.addAttribute("juegos", juegosUnicos);
        model.addAttribute("cantidades", cantidades);
        model.addAttribute("total", total);
        model.addAttribute("totalItems", totalItems);
        return "carrito";
    }

    @PostMapping("/agregar/{id}")
    public String agregar(@PathVariable Long id, HttpSession session) {
        Videojuego juego = service.obtenerPorId(id);
        if (juego != null) {
            Map<Long, Integer> cantidades = obtenerCantidades(session);
            cantidades.merge(id, 1, Integer::sum);
        }
        return "redirect:/carrito";
    }

    @PostMapping("/reducir/{id}")
    public String reducir(@PathVariable Long id, HttpSession session) {
        Map<Long, Integer> cantidades = obtenerCantidades(session);
        if (cantidades.containsKey(id)) {
            int nueva = cantidades.get(id) - 1;
            if (nueva <= 0) {
                cantidades.remove(id);
            } else {
                cantidades.put(id, nueva);
            }
        }
        return "redirect:/carrito";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, HttpSession session) {
        Map<Long, Integer> cantidades = obtenerCantidades(session);
        cantidades.remove(id);
        return "redirect:/carrito";
    }

    @PostMapping("/vaciar")
    public String vaciar(HttpSession session) {
        session.removeAttribute("cantidades");
        return "redirect:/carrito";
    }

    @PostMapping("/comprar")
    public String comprar(HttpSession session, Model model) {
        Map<Long, Integer> cantidades = obtenerCantidades(session);
        double total = 0;
        int totalItems = 0;
        for (Map.Entry<Long, Integer> entry : cantidades.entrySet()) {
            Videojuego juego = service.obtenerPorId(entry.getKey());
            if (juego != null) {
                total += juego.getPrecio() * entry.getValue();
                totalItems += entry.getValue();
            }
        }
        model.addAttribute("total", total);
        model.addAttribute("cantidad", totalItems);
        session.removeAttribute("cantidades");
        return "confirmacion";
    }

    @SuppressWarnings("unchecked")
    private Map<Long, Integer> obtenerCantidades(HttpSession session) {
        Map<Long, Integer> cantidades = (Map<Long, Integer>) session.getAttribute("cantidades");
        if (cantidades == null) {
            cantidades = new LinkedHashMap<>();
            session.setAttribute("cantidades", cantidades);
        }
        return cantidades;
    }
}