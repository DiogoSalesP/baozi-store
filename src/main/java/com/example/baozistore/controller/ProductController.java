package com.example.baozistore.controller;

import com.example.baozistore.model.Product;
import com.example.baozistore.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository repository;

    public ProductController(ProductRepository repository) { this.repository = repository; }

    @PostMapping
    public Product save(@RequestBody Product product) { return repository.save(product); }

    @GetMapping
    public List<Product> findAll() { return repository.findAll(); }

    @GetMapping("{id}")
    public Product findById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Long id) { repository.deleteById(id); }

    @PutMapping("{id}")
    public Product update(@PathVariable Long id, @RequestBody Product newProduct) {
        Product product = findById(id);
        product.setName(newProduct.getName());
        product.setPrice(newProduct.getPrice());
        product.setInventory(newProduct.getInventory());
        return repository.save(product);
    }

}
