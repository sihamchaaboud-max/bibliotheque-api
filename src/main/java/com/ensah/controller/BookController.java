package com.ensah.bibliotheque.controller;

import com.ensah.bibliotheque.model.Book;
import com.ensah.bibliotheque.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController : cette classe reçoit des requêtes HTTP et répond en JSON
// @RequestMapping("/books") : toutes les URL de cette classe commencent par /books
@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    // GET /books → liste de tous les livres (200)
    @GetMapping
    public List<Book> listerLivres() {
        return service.trouverTous();
    }

    // GET /books/1 → un livre (200 ou 404)
    // @PathVariable : prend le "1" dans l'URL et le met dans la variable id
    @GetMapping("/{id}")
    public Book voirLivre(@PathVariable Long id) {
        return service.trouverParId(id);
    }

    // POST /books → ajoute un livre (201)
    // @RequestBody : transforme le JSON reçu en objet Book
    // @Valid : vérifie les règles (@NotBlank) de Book
    @PostMapping
    public ResponseEntity<Book> ajouterLivre(@Valid @RequestBody Book livre) {
        Book cree = service.ajouter(livre);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree); // 201
    }

    // PUT /books/1 → modifie un livre (200 ou 404)
    @PutMapping("/{id}")
    public Book modifierLivre(@PathVariable Long id, @Valid @RequestBody Book livre) {
        return service.modifier(id, livre);
    }

    // DELETE /books/1 → supprime un livre (204 ou 404)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerLivre(@PathVariable Long id) {
        service.supprimer(id);
        return ResponseEntity.noContent().build(); // 204 : succès, réponse vide
    }
}