/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventorygui;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The ProductManager class manages a collection of products
 * and provides methods to add, view, update, and delete products.
 */
public class ProductManager {
    // Using HashMap for efficient lookup by productId
    private Map<String, Product> productMap;
    
    /**
     * Constructor initializes the product storage
     */
    public ProductManager() {
        productMap = new HashMap<>();
    }
    
    /**
     * Adds a new product to the collection
     * @param product the product to add
     * @return true if successfully added, false if the product ID already exists
     */
    public boolean addProduct(Product product) {
        // Validate that the product is not null and has an ID
        if (product == null || product.getProductId() == null || product.getProductId().trim().isEmpty()) {
            return false;
        }
        
        // Check if the product ID already exists
        if (productMap.containsKey(product.getProductId())) {
            return false;
        }
        
        // Add the product to the map
        productMap.put(product.getProductId(), product);
        return true;
    }
    
    /**
     * Returns all products in the collection
     * @return a list of all products
     */
    public List<Product> viewProducts() {
        return new ArrayList<>(productMap.values());
    }
    
    /**
     * Updates a product by its ID
     * @param productId the ID of the product to update
     * @param updatedProduct the updated product data
     * @return true if successfully updated, false if the product ID doesn't exist
     */
    public boolean updateProduct(String productId, Product updatedProduct) {
        // Validate that the product ID exists
        if (productId == null || !productMap.containsKey(productId)) {
            return false;
        }
        
        // Get the existing product
        Product existingProduct = productMap.get(productId);
        
        // Update the product fields
        existingProduct.setName(updatedProduct.getName());
        existingProduct.setQuantity(updatedProduct.getQuantity());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.updateTimestamp(); // Update the timestamp
        
        return true;
    }
    
    /**
     * Deletes a product by its ID
     * @param productId the ID of the product to delete
     * @return true if successfully deleted, false if the product ID doesn't exist
     */
    public boolean deleteProduct(String productId) {
        // Validate that the product ID exists
        if (productId == null || !productMap.containsKey(productId)) {
            return false;
        }
        
        // Remove the product from the map
        productMap.remove(productId);
        return true;
    }
    
    /**
     * Searches for a product by its ID
     * @param productId the ID of the product to search for
     * @return the product if found, null otherwise
     */
    public Product getProductById(String productId) {
        return productMap.get(productId);
    }
    
    /**
     * Checks if a product with the given ID exists
     * @param productId the ID to check
     * @return true if the product exists, false otherwise
     */
    public boolean productExists(String productId) {
        return productMap.containsKey(productId);
    }
}