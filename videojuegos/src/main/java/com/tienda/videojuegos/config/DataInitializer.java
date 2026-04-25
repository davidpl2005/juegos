package com.tienda.videojuegos.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.tienda.videojuegos.model.Videojuego;
import com.tienda.videojuegos.repository.VideojuegoRepository;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initData(VideojuegoRepository repo) {
        return args -> {
            repo.save(crearJuego("The Legend of Zelda: TOTK",
                    "Explora el reino de Hyrule en una épica aventura de mundo abierto.",
                    "Aventura",
                    "https://images.igdb.com/igdb/image/upload/t_cover_big/co5vmg.webp",
                    69.99, 15));
            repo.save(crearJuego("God of War Ragnarök",
                    "Kratos y Atreus viajan por los nueve reinos enfrentando a los dioses nórdicos.",
                    "Acción", "https://upload.wikimedia.org/wikipedia/en/e/ee/God_of_War_Ragnar%C3%B6k_cover.jpg",
                    59.99, 10));
            repo.save(crearJuego("Hogwarts Legacy",
                    "Vive tu propia aventura mágica en el mundo del universo de Harry Potter.",
                    "RPG", "https://upload.wikimedia.org/wikipedia/en/4/4c/Hogwarts_Legacy_cover.jpg",
                    49.99, 20));
            repo.save(crearJuego("Elden Ring",
                    "Un RPG de mundo abierto en un oscuro universo de fantasía creado por FromSoftware.",
                    "RPG", "https://upload.wikimedia.org/wikipedia/en/b/b9/Elden_Ring_Box_art.jpg",
                    54.99, 8));
            repo.save(crearJuego("FIFA 24",
                    "La experiencia de fútbol más realista con licencias oficiales de todo el mundo.",
                    "Deportes", "https://upload.wikimedia.org/wikipedia/en/3/31/FC_24_cover.jpg",
                    39.99, 25));
            repo.save(crearJuego("Cyberpunk 2077",
                    "Un RPG de mundo abierto en Night City, una megalópolis obsesionada con el poder.",
                    "RPG", "https://upload.wikimedia.org/wikipedia/en/9/9f/Cyberpunk_2077_box_art.jpg",
                    29.99, 12));
            repo.save(crearJuego("Mario Kart 8 Deluxe",
                    "Carreras divertidas con personajes de Nintendo.",
                    "Carreras",
                    "https://upload.wikimedia.org/wikipedia/en/b/b5/MarioKart8Boxart.jpg",
                    44.99, 18));
        };
    }

    private Videojuego crearJuego(String nombre, String desc, String genero, String img, double precio, int stock) {
        Videojuego v = new Videojuego();
        v.setNombre(nombre);
        v.setDescripcion(desc);
        v.setGenero(genero);
        v.setImagen(img);
        v.setPrecio(precio);
        v.setStock(stock);
        return v;
    }
}