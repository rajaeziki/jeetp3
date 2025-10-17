package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    // Recherche les produits dont le nom contient la chaîne (insensible à la casse)
 List<Produit> findByNomContainingIgnoreCase(String nom);

         // Recherche les produits par catégorie exacte
  List<Produit> findByCategorie(String categorie);

 // Recherche les produits dont le prix est supérieur à la valeur donnée
 List<Produit> findByPrixGreaterThan(Double prix);

// Recherche les produits avec une quantité en stock supérieure
 List<Produit> findByQuantiteGreaterThan(Integer quantite);

 // Recherche les produits dans un intervalle de prix
 List<Produit> findByPrixBetween(Double minPrix, Double maxPrix);

    List<Produit> findAll();
}
