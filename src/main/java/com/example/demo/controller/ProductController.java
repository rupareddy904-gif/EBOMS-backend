
package com.example.demo.controller;

import com.example.demo.dto.ProductRequestDto;
import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Add a new product with validation
    @PostMapping
    public Product saveProduct(@Valid @RequestBody ProductRequestDto dto) {

        Product product = new Product();

        product.setProductName(dto.getProductName());
        product.setSku(dto.getSku());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());
product.setCategory(dto.getCategory());
product.setQuantity(dto.getQuantity());
product.setStatus(dto.getStatus());
        return productService.saveProduct(product);
    }

    // Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public Optional<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Update product
    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }
}
