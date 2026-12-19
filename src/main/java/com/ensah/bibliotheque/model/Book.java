package com.ensah.bibliotheque.model;

import jakarta.validation.constraints.NotBlank;

// Book represente un livre de la biblio
public class Book {

    // Les "attributs" : ce qu'un livre possède
    private Long id;            // numéro unique du livre

    @NotBlank(message = "Le titre est obligatoire")
    private String titre;       // ne doit pas être vide

    @NotBlank(message = "L'auteur est obligatoire")
    private String auteur;      // ne doit pas être vide

    private int anneePublication;

    public Book() {
    }

    public Book(Long id, String titre, String auteur, int anneePublication) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getAuteur() { return auteur; }
    public void setAuteur(String auteur) { this.auteur = auteur; }

    public int getAnneePublication() { return anneePublication; }
    public void setAnneePublication(int anneePublication) {
        this.anneePublication = anneePublication;
    }
}