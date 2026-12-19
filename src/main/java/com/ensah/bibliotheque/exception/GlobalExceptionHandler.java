package com.ensah.bibliotheque.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

// @RestControllerAdvice : attrape les erreurs de tous les contrôleurs
// et les transforme en réponses JSON propres
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Livre introuvable → code 404
    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<Map<String, Object>> livreIntrouvable(BookNotFoundException e) {
        Map<String, Object> erreur = new LinkedHashMap<>();
        erreur.put("status", 404);
        erreur.put("message", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erreur);
    }

    // Données invalides (titre vide, etc.) → code 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> donneesInvalides(MethodArgumentNotValidException e) {
        Map<String, String> champs = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(f -> champs.put(f.getField(), f.getDefaultMessage()));

        Map<String, Object> erreur = new LinkedHashMap<>();
        erreur.put("status", 400);
        erreur.put("erreurs", champs);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erreur);
    }
}