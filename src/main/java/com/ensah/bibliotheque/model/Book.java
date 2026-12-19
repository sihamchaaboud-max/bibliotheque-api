package com.ensah.bibliotheque.model;

import jakarta.validation.constraints.NotBlank;

// Book représente UN livre de la bibliothèque
public class Book {

    // Les "attributs" : ce qu'un livre possède
    private Long id;            // numéro unique du livre

    @NotBlank(message = "Le titre est obligatoire")
    private String titre;       // ne doit pas être vide

    @NotBlank(message = "L'auteur est obligatoire")
    private String auteur;      // ne doit pas être vide

    private int anneePublication;

    // Constructeur vide : nécessaire pour transformer le JSON en Book
    public Book() {
    }

    // Constructeur complet : pratique pour créer un livre rapidement
    public Book(Long id, String titre, String auteur, int anneePublication) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
    }

    // Getters : pour LIRE un attribut
    // Setters : pour MODIFIER un attribut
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