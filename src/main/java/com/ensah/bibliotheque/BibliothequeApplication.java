package com.ensah.bibliotheque;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Cette annotation dit : "Ceci est une application Spring Boot"
@SpringBootApplication
public class BibliothequeApplication {

    // main = le point de départ de tout programme Java
    public static void main(String[] args) {
        // Démarre le serveur web (par défaut sur le port 8080)
        SpringApplication.run(BibliothequeApplication.class, args);
    }
}