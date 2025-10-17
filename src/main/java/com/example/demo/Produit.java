package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.*;

@Entity                          // Indique que cette classe est une entité JPA
@Table(name = "produits")
public class Produit {
    @Id                         // Indique la clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incrémentation
    private Long id;
    @Column(name = "nom", nullable = false, length = 100)
    private String nom;
    @Column(name = "description", length = 100)
    private String description;
    @Column(name = "prix", length = 100)
    private Double prix;
    @Column(name = "quantite", length = 100)
    private int quantite;
    @Column(name = "categorie", length = 100)
    private String categorie;

    public Produit(String description, Long id, String nom, Double prix, int quantite, String categorie) {
        this.description = description;
        this.id = id;
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
        this.categorie = categorie;
    }

    public Produit() {

    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }
}
