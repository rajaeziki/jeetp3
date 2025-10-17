package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class ProduitServicelmpl implements ProduitService {
    private final ProduitRepository produitRepository;

    public ProduitServicelmpl(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    @Override
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    @Override
    public Optional<Produit> getProduitById(Long id) {
        return produitRepository.findById(id);
    }

    @Override
    public Produit createProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    @Override
    public Produit updateProduit(Long id, Produit produit) {
        Optional<Produit> existing = produitRepository.findById(id);
        if (existing.isPresent()) {
            Produit p = existing.get();
            p.setNom(produit.getNom());
            p.setDescription(produit.getDescription());
            p.setPrix(produit.getPrix());
            p.setQuantite(produit.getQuantite());
            p.setCategorie(produit.getCategorie());
            return produitRepository.save(p);
        } else {
            throw new RuntimeException("Produit non trouvé avec ID : " + id);
        }
    }

    @Override
    public void deleteProduit(Long id) {
        produitRepository.deleteById(id);
    }

    @Override
    public List<Produit> searchByNom(String nom) {
        return produitRepository.findByNomContainingIgnoreCase(nom);
    }

    @Override
    public List<Produit> findByCategorie(String categorie) {
        return produitRepository.findByCategorie(categorie);
    }

    @Override
    public List<Produit> findByPrixGreaterThan(Double prix) {
        return produitRepository.findByPrixGreaterThan(prix);
    }

    @Override
    public List<Produit> findByPrixBetween(Double minPrix, Double maxPrix) {
        return produitRepository.findByPrixBetween(minPrix, maxPrix);
    }
}
