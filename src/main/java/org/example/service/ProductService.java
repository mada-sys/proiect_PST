package org.example.service;

import org.example.model.Product;
import org.example.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product save(Product product) { // Adaugă asta pentru POST
        return productRepository.save(product);
    }

    public void deleteById(Integer id) { // Folosește Integer aici!
        productRepository.deleteById(id);
    }

    // Adaugă această metodă în ProductService
    public Product findById(Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product update(Integer id, Product updatedProduct) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setNume(updatedProduct.getNume());
                    product.setDescriere(updatedProduct.getDescriere());
                    product.setPretStandard(updatedProduct.getPretStandard());
                    return productRepository.save(product);
                }).orElse(null);
    }

    public Product applyPatch(Integer id, Map<String, Object> updates) {
        Product product = productRepository.findById(id).orElseThrow();

        updates.forEach((key, value) -> {
            switch (key) {
                case "nume" -> product.setNume((String) value);
                case "descriere" -> product.setDescriere((String) value);
                case "pretStandard" -> product.setPretStandard(Double.valueOf(value.toString()));
            }
        });

        return productRepository.save(product);
    }
}