package com.playground.redis;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RestController
public class Controller {
    private final Repository repository;

    public Controller(Repository repository){
        this.repository=repository;
    }

    @PostMapping
    @CachePut(value = "product", key = "#result.id")
    public ResponseEntity<Product> create(@RequestBody Product product){
        Product savedProduct = repository.save(product);
        return ResponseEntity.ok(savedProduct);
    }

    @GetMapping("/{id}")
    @Cacheable(value = "product", key = "#id")
    public ResponseEntity<Product> read(@PathVariable Long id){
        Optional<Product> optionalProduct = repository.findById(id);
        if(optionalProduct.isEmpty()) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(optionalProduct.get());
    }

    @PutMapping("/{id}")
    @CachePut(value = "product", key = "#result.id")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product product) {
        Product existingProduct = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if(product.name!=null) existingProduct.name = product.name;
        if(product.price!=null) existingProduct.price = product.price;
        if(product.description!=null) existingProduct.description = product.description;
        Product savedProduct = repository.save(existingProduct);
        return ResponseEntity.ok(savedProduct);
    }

    @DeleteMapping("/{id}")
    @CacheEvict(value = "product", key = "#id")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(!repository.existsById(id))
            return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
