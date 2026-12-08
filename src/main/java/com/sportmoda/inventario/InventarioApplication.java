package com.sportmoda.inventario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal del backend de Sport Moda.
 * Spring Boot explora este paquete y sus subpaquetes para encontrar
 * controladores, servicios, repositorios y entidades.
 */
@SpringBootApplication
public class InventarioApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventarioApplication.class, args);
    }
}
