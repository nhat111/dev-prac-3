package com.ftjava.order.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Day 10 starting point — deliberately naive. List everything wrong with it before you start. */
@RestController
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @GetMapping("/products")
    public List<Product> all(@RequestParam(required = false) String category) {
        return category == null ? repo.findAll() : repo.findByCategory(category);
    }

    @GetMapping("/products/{id}")
    public Product one(@PathVariable Long id) {
        return repo.findById(id).get();
    }

    @PostMapping("/products")
    public Product create(@RequestBody Product p) {
        return repo.save(p);
    }
}
