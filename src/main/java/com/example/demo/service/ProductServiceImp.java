package com.example.demo.service;

import com.example.demo.entities.Product;
import com.example.demo.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImp implements ProductService{


    private final ProductRepository productRepository;

    // Seuil pour le stock faible
    private static final int LOW_STOCK_THRESHOLD = 10;

    @Autowired
    public ProductServiceImp(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    @Transactional
    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    @Transactional
    @Override
    public Optional<Product> findById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID de produit invalide");
        }
        return productRepository.findById(id);
    }

    @Override
    public Product createProduct(Product product) {
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du produit est obligatoire");
        }
        return productRepository.save(product);
    }

    @Transactional
    @Override
    public List<Product> findByNameContaining(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<Product> findLowStockProducts() {
        return productRepository.findByQuantityLessThanEqual(LOW_STOCK_THRESHOLD);
    }

    @Override
    public Product addStock(Long productId, Integer quantity) {
        // Validation des paramètres
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("La quantité à ajouter doit être positive");
        }

        // Récupération du produit
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'ID: " + productId));

        // Ajout de la quantité
        int newQuantity = product.getQuantity() + quantity;
        product.setQuantity(newQuantity);

        return productRepository.save(product);
    }

    @Override
    public Product removeStock(Long productId, Integer quantity) {
        // Validation des paramètres
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("La quantité à retirer doit être positive");
        }

        // Récupération du produit
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'ID: " + productId));

        // Vérification du stock suffisant
        if (product.getQuantity() < quantity) {
            throw new RuntimeException(
                    "Stock insuffisant. Disponible: " + product.getQuantity() +
                            ", Demandé: " + quantity
            );
        }

        // Retrait de la quantité
        int newQuantity = product.getQuantity() - quantity;
        product.setQuantity(newQuantity);

        return productRepository.save(product);
    }
}
