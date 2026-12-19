package com.ensah.bibliotheque.repository;

import com.ensah.bibliotheque.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// @Repository : dit à Spring "cette classe s'occupe du stockage des données"
@Repository
public class BookRepository {

    // Notre "base de données" : une Map (clé = id du livre, valeur = le livre)
    private final Map<Long, Book> livres = new LinkedHashMap<>();

    // Compteur pour donner un id différent à chaque nouveau livre
    private long prochainId = 1;

    // Constructeur : on ajoute 2 livres d'exemple au démarrage
    public BookRepository() {
        sauvegarder(new Book(null, "Le Petit Prince", "Antoine de Saint-Exupéry", 1943));
        sauvegarder(new Book(null, "L'Étranger", "Albert Camus", 1942));
    }

    // Renvoie tous les livres
    public List<Book> trouverTous() {
        return new ArrayList<>(livres.values());
    }

    // Cherche un livre par son id (Optional = "peut-être vide" si absent)
    public Optional<Book> trouverParId(Long id) {
        return Optional.ofNullable(livres.get(id));
    }

    // Ajoute un nouveau livre OU remplace un livre existant
    public Book sauvegarder(Book livre) {
        if (livre.getId() == null) {      // nouveau livre : pas encore d'id
            livre.setId(prochainId++);    // on lui donne l'id, puis on augmente le compteur
        }
        livres.put(livre.getId(), livre);
        return livre;
    }

    // Vérifie si un livre existe
    public boolean existe(Long id) {
        return livres.containsKey(id);
    }

    // Supprime un livre
    public void supprimer(Long id) {
        livres.remove(id);
    }
}