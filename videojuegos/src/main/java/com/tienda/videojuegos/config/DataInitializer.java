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
                        // === ROCKSTAR GAMES ===
                        repo.save(crearJuego("Grand Theft Auto V",
                                        "Tres criminales planean el golpe perfecto en la corrupta Los Santos. Mundo abierto sin límites.",
                                        "Acción",
                                        "src/main/resources/static/img/gtav.jpg",
                                        29.99, 50));
                        repo.save(crearJuego("Red Dead Redemption 2",
                                        "La épica historia de Arthur Morgan y la pandilla Van der Linde en el ocaso del Lejano Oeste.",
                                        "Aventura",
                                        "src/main/resources/static/img/red.jpg",
                                        39.99, 20));
                        repo.save(crearJuego("GTA: San Andreas",
                                        "CJ regresa a los barrios de Los Santos para salvar a su familia y limpiar su nombre.",
                                        "Acción",
                                        "src/main/resources/static/img/gta.jpg",
                                        14.99, 30));

                        // === INDIE / HOLLOW KNIGHT Y SIMILARES ===
                        repo.save(crearJuego("Hollow Knight",
                                        "Un épico juego de acción-aventura en un vasto reino subterráneo de insectos y héroes.",
                                        "Metroidvania",
                                        "src/main/resources/static/img/hollow.jpg",
                                        14.99, 40));
                        repo.save(crearJuego("Hollow Knight: Silksong",
                                        "Hornet, la princesa cautiva, se convierte en cazadora en un nuevo y deslumbrante reino.",
                                        "Metroidvania",
                                        "src/main/resources/static/img/silksong.jpg",
                                        29.99, 35));
                        repo.save(crearJuego("Celeste",
                                        "Ayuda a Madeline a sobrevivir el ascenso a la Montaña Celeste en este plataformero de precisión.",
                                        "Plataformas",
                                        "src/main/resources/static/img/celeste.jpg",
                                        19.99, 25));
                        repo.save(crearJuego("Ori and the Will of the Wisps",
                                        "Un hermoso metroidvania sobre el guardián Ori en un viaje de esperanza a través de bosques encantados.",
                                        "Metroidvania",
                                        "src/main/resources/static/img/ori.jpg",
                                        29.99, 18));
                        repo.save(crearJuego("Hades",
                                        "Escapa del inframundo griego en este roguelike frenético con una narrativa progresiva increíble.",
                                        "Roguelike",
                                        "src/main/resources/static/img/hades.jpg",
                                        24.99, 22));
                        repo.save(crearJuego("Stardew Valley",
                                        "Hereda la granja de tu abuelo y construye una nueva vida en el tranquilo Valle Stardew.",
                                        "Simulación",
                                        "src/main/resources/static/img/stardew.jpg",
                                        13.99, 60));

                        // === ACCIÓN / AVENTURA AAA ===
                        repo.save(crearJuego("The Legend of Zelda: Tears of the Kingdom",
                                        "Explora Hyrule desde sus cielos hasta sus profundidades en una épica aventura de mundo abierto.",
                                        "Aventura",
                                        "src/main/resources/static/img/zeld.jpg",
                                        69.99, 15));
                        repo.save(crearJuego("God of War Ragnarök",
                                        "Kratos y Atreus viajan por los nueve reinos para evitar el fin del mundo nórdico.",
                                        "Acción",
                                        "src/main/resources/static/img/god.jpg",
                                        59.99, 10));
                        repo.save(crearJuego("Elden Ring",
                                        "Un oscuro RPG de mundo abierto creado por FromSoftware y George R.R. Martin.",
                                        "RPG", "src/main/resources/static/img/elden.jpg",
                                        54.99, 8));
                        repo.save(crearJuego("Cyberpunk 2077",
                                        "Conviértete en V, un mercenario en Night City, en este RPG de mundo abierto futurista.",
                                        "RPG",
                                        "src/main/resources/static/img/cyberpubk.jpg",
                                        29.99, 12));
                        repo.save(crearJuego("Hogwarts Legacy",
                                        "Explora el mundo mágico de Harry Potter en el siglo XIX y descubre tu destino en Hogwarts.",
                                        "RPG",
                                        "src/main/resources/static/img/hogwarts.jpg",
                                        49.99, 20));
                        repo.save(crearJuego("Spider-Man 2",
                                        "Peter Parker y Miles Morales luchan juntos contra Venom y Kraven en Nueva York.",
                                        "Acción",
                                        "src/main/resources/static/img/spiderman.jpg",
                                        69.99, 14));
                        repo.save(crearJuego("Batman: Arkham Knight",
                                        "La conclusión épica de la trilogía Arkham. El Caballero de la Noche enfrenta a sus peores villanos.",
                                        "Acción",
                                        "src/main/resources/static/img/batman.jpg",
                                        19.99, 16));

                        // === TERROR / SURVIVAL ===
                        repo.save(crearJuego("Resident Evil Village",
                                        "Ethan Winters llega a una aldea europea aterradora para rescatar a su hija secuestrada.",
                                        "Terror",
                                        "src/main/resources/static/img/resident.jpg",
                                        39.99, 11));
                        repo.save(crearJuego("The Last of Us Part I",
                                        "Joel y Ellie atraviesan una América post-apocalíptica infestada de infectados y sobrevivientes peligrosos.",
                                        "Aventura",
                                        "src/main/resources/static/img/thelast.jpg",
                                        49.99, 9));

                        // === DEPORTES / CARRERAS ===
                        repo.save(crearJuego("FIFA 24",
                                        "La experiencia de fútbol más completa con licencias oficiales de todo el mundo.",
                                        "Deportes", "src/main/resources/static/img/fifa.jpg",
                                        39.99, 25));
                        repo.save(crearJuego("Forza Horizon 5",
                                        "Conduce cientos de autos en un mundo abierto en México con paisajes espectaculares.",
                                        "Carreras",
                                        "src/main/resources/static/img/forza.jpg",
                                        49.99, 17));
                        repo.save(crearJuego("Mario Kart 8 Deluxe",
                                        "Carreras locas y llenas de ítems con los personajes más icónicos de Nintendo.",
                                        "Carreras",
                                        "src/main/resources/static/img/mario.jpg",
                                        44.99, 18));

                        // === FIGHTING / ESTRATEGIA ===
                        repo.save(crearJuego("Mortal Kombat 1",
                                        "Un nuevo universo, un nuevo capítulo. La brutalidad MK en su mejor versión jamás vista.",
                                        "Pelea",
                                        "src/main/resources/static/img/mortal.jpg",
                                        59.99, 13));
                        repo.save(crearJuego("Baldur's Gate 3",
                                        "Un RPG por turnos masivo basado en D&D. Crea tu historia en el Olvidado Reinos.",
                                        "RPG",
                                        "src/main/resources/static/img/baldur.jpg",
                                        59.99, 7));
                        repo.save(crearJuego("Minecraft",
                                        "El juego de construcción y supervivencia más vendido de la historia. Tu imaginación sin límites.",
                                        "Sandbox", "src/main/resources/static/img/minecraft.jpg",
                                        26.99, 100));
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