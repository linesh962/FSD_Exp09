package com.example.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

// Holds the data. Spring creates one object of this class (a bean).
@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>(List.of(
            new Product(1, "Laptop", 65000),
            new Product(2, "Keyboard", 1500)));
    private int nextId = 3;

    public synchronized List<Product> findAll() {
        return List.copyOf(products);
    }

    public synchronized Optional<Product> findById(int id) {
        return products.stream().filter(p -> p.getId() == id).findFirst();
    }

    // The server assigns the ID, so two products can never share one
    public synchronized Product add(String name, double price) {
        Product product = new Product(nextId++, name, price);
        products.add(product);
        return product;
    }
}
