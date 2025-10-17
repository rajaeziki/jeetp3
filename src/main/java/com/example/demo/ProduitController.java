package com.example.demo;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController                                      // Indique que c’est un contrôleur REST
@RequestMapping("/api/produits")                     // Base du chemin d’accès à l’API
@CrossOrigin(origins = "*")
public class ProduitController {
    private final ProduitService produitService;
    // 🔧 Injection du service via le constructeur
    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }

    // === 🧾 CRUD : GET, POST, PUT, DELETE ===

    // 1️⃣ Récupérer tous les produits
    @GetMapping
    public ResponseEntity<List<Produit>> getAllProduits() {
        List<Produit> produits = produitService.getAllProduits();
        return ResponseEntity.ok(produits);
    }

    // 2️⃣ Récupérer un produit par ID
    @GetMapping("/{id}")
    public ResponseEntity<Produit> getProduitById(@PathVariable Long id) {
        Optional<Produit> produit = produitService.getProduitById(id);
        return produit.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3️⃣ Créer un nouveau produit
    @PostMapping
    public ResponseEntity<Produit> createProduit(@RequestBody Produit produit) {
        Produit newProduit = produitService.createProduit(produit);
        return ResponseEntity.ok(newProduit);
    }

    // 4️⃣ Mettre à jour un produit existant
    @PutMapping("/{id}")
    public ResponseEntity<Produit> updateProduit(@PathVariable Long id, @RequestBody Produit produit) {
        try {
            Produit updatedProduit = produitService.updateProduit(id, produit);
            return ResponseEntity.ok(updatedProduit);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 5️⃣ Supprimer un produit
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduit(@PathVariable Long id) {
        produitService.deleteProduit(id);
        return ResponseEntity.noContent().build();
    }

    // === 🔎 MÉTHODES DE RECHERCHE ===

    // Recherche par nom (contient, insensible à la casse)
    @GetMapping("/search")
    public ResponseEntity<List<Produit>> searchByNom(@RequestParam String nom) {
        List<Produit> results = produitService.searchByNom(nom);
        return ResponseEntity.ok(results);
    }

    // Recherche par catégorie
    @GetMapping("/categorie/{categorie}")
    public ResponseEntity<List<Produit>> findByCategorie(@PathVariable String categorie) {
        List<Produit> results = produitService.findByCategorie(categorie);
        return ResponseEntity.ok(results);
    }

    // Recherche par prix minimum
    @GetMapping("/prix/min/{prix}")
    public ResponseEntity<List<Produit>> findByPrixGreaterThan(@PathVariable Double prix) {
        List<Produit> results = produitService.findByPrixGreaterThan(prix);
        return ResponseEntity.ok(results);
    }

    // Recherche par intervalle de prix
    @GetMapping("/prix/entre")
    public ResponseEntity<List<Produit>> findByPrixBetween(
            @RequestParam Double min,
            @RequestParam Double max) {
        List<Produit> results = produitService.findByPrixBetween(min, max);
        return ResponseEntity.ok(results);
    }
}
