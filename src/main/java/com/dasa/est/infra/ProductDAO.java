package main.java.com.dasa.est.infra;

import java.util.List;
import java.util.Optional;

import main.java.com.dasa.est.domain.Product;

public interface ProductDAO {
    Product create(Product p);
    Optional<Product> findById(Long id);
    Optional<Product> findBySku(String sku);
    List<Product> findAll();
    Product update(Product p);
    boolean deleteById(Long id);
}