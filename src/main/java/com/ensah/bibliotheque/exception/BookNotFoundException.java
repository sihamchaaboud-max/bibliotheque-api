package com.ensah.bibliotheque.exception;

// Notre propre erreur : "livre introuvable"
// RuntimeException = une erreur qu'on peut lancer avec "throw" quand on veut
public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(Long id) {
        super("Livre introuvable avec l'id " + id);
    }
}