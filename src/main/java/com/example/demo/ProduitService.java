package com.example.demo;

import java.util.List;
import java.util.Optional;

public interface ProduitService {
    // === OPÉRATIONS CRUD DE BASE ===

  // Récupère tous les produits
List<Produit> getAllProduits();
// Récupère un produit par son ID (retourne Optional pour gérer les absences)
 Optional<Produit> getProduitById(Long id);

// Crée un nouveau produit
Produit createProduit(Produit produit);
 // Met à jour un produit existant
 Produit updateProduit(Long id, Produit produit);

 // Supprime un produit par son ID
 void deleteProduit(Long id);

    // === MÉTHODES DE RECHERCHE ET FILTRAGE ===
 // Recherche par nom (contient, insensible à la casse)
  List<Produit> searchByNom(String nom);

  // Recherche par catégorie exacte
 List<Produit> findByCategorie(String categorie);
 // Filtre par prix minimum
 List<Produit> findByPrixGreaterThan(Double prix);
 // Filtre par intervalle de prix
    List<Produit> findByPrixBetween(Double minPrix, Double maxPrix);
}
