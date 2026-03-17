package com.greatlearning.great_kart.controller;

import com.greatlearning.great_kart.entity.Product;
import com.greatlearning.great_kart.repository.ProductRepository;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/products")
    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {

        return productRepository.save(product);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<?> searchProduct(@PathVariable Long id) {
        Optional<Product> product = productRepository.findById(id);
       /* if (product.isPresent()) {
            ResponseEntity.ok(product.get());
        }
        return ResponseEntity.notFound().build();*/

        return productRepository.findById(id)
                        .map(ResponseEntity:: ok)
                .orElse(ResponseEntity.notFound().build());


    }

    // Get - Getting the resource
    // Post - Add new resource
    // Patch - Update existing resource
    // Put - Replace existing resource
    // Delete - Delete a resource

    @PatchMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product updatedProduct){

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if(updatedProduct.getName() != null){
            existingProduct.setName(updatedProduct.getName());
        }

        if(updatedProduct.getPrice() != null){
            existingProduct.setPrice(updatedProduct.getPrice());
        }

        return ResponseEntity.ok(productRepository.save(existingProduct));
    }

    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable Long id){

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));

        productRepository.delete(product);

        return "Product deleted successfully";
    }

    @GetMapping("/search-product")
    public ResponseEntity<?> searchByName(@RequestParam String name){
        return productRepository.findByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }
}
