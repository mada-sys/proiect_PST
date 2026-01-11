package org.example.controller;

import org.example.model.Product;
import org.example.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/{id}")
    public Product getOne(@PathVariable Integer id) {
        return productService.findById(id);
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        // Dacă ai eroare și aici, asigură-te că în Service metoda de salvare se numește save
        return productService.save(product);
    }

    @DeleteMapping("/{id}") // Șterge o haină după ID
    public void delete(@PathVariable Integer id) {
        productService.deleteById(id);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Integer id, @RequestBody Product product) {
        return productService.update(id, product);
    }

    @PatchMapping("/{id}")
    public Product patchProduct(@PathVariable Integer id, @RequestBody Map<String, Object> updates) {
        return productService.applyPatch(id, updates);
    }
}
