package com.ensah.bibliotheque.service;

import com.ensah.bibliotheque.exception.BookNotFoundException;
import com.ensah.bibliotheque.model.Book;
import com.ensah.bibliotheque.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service : dit à Spring "cette classe contient la logique de l'application"
@Service
public class BookService {

    private final BookRepository repository;

    // Spring donne automatiquement le repository ici (injection de dépendance)
    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> trouverTous() {
        return repository.trouverTous();
    }

    public Book trouverParId(Long id) {
        // Si le livre n'existe pas, on lance notre erreur (qui deviendra un 404)
        return repository.trouverParId(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    public Book ajouter(Book livre) {
        livre.setId(null); // on force un nouvel id, même si le client en a envoyé un
        return repository.sauvegarder(livre);
    }

    public Book modifier(Long id, Book livre) {
        if (!repository.existe(id)) {
            throw new BookNotFoundException(id);
        }
        livre.setId(id); // on garde le même id
        return repository.sauvegarder(livre);
    }

    public void supprimer(Long id) {
        if (!repository.existe(id)) {
            throw new BookNotFoundException(id);
        }
        repository.supprimer(id);
    }
}