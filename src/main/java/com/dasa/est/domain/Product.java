package main.java.com.dasa.est.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Objects;

public class Product {
    private Long id; // gerado pelo banco (auto-increment)
    private String sku;
    private String name;
    private BigDecimal price;
    private int quantity;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Product(String sku, String name, BigDecimal price, int quantity) {
        if (sku == null || sku.isBlank()) throw new BusinessException("SKU inválido");
        if (name == null || name.isBlank()) throw new BusinessException("Nome inválido");
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) throw new BusinessException("Preço inválido");
        if (quantity < 0) throw new BusinessException("Quantidade inicial inválida");

        this.sku = sku.trim();
        this.name = name.trim();
        this.price = price.setScale(2, RoundingMode.HALF_UP);
        this.quantity = quantity;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Regras de negócio (>= 4)
    public void addStock(int qty) {
        if (qty <= 0) throw new BusinessException("Quantidade a adicionar deve ser > 0");
        this.quantity += qty;
        touch();
    }

    public void removeStock(int qty) {
        if (qty <= 0) throw new BusinessException("Quantidade a remover deve ser > 0");
        if (qty > this.quantity) throw new BusinessException("Estoque insuficiente");
        this.quantity -= qty;
        touch();
    }

    /** percent: 0–90 (ex: 10 = 10%) */
    public void applyDiscount(BigDecimal percent) {
        if (percent == null) throw new BusinessException("Desconto inválido");
        if (percent.compareTo(BigDecimal.ZERO) < 0 || percent.compareTo(new BigDecimal("90")) > 0) {
            throw new BusinessException("Desconto deve estar entre 0% e 90%");
        }
        BigDecimal factor = BigDecimal.ONE.subtract(percent.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP));
        this.price = this.price.multiply(factor).setScale(2, RoundingMode.HALF_UP);
        touch();
    }

    public boolean isLowStock(int minLevel) {
        if (minLevel < 0) throw new BusinessException("Nível mínimo inválido");
        return this.quantity < minLevel;
    }

    public BigDecimal totalValue() {
        return this.price.multiply(new BigDecimal(this.quantity)).setScale(2, RoundingMode.HALF_UP);
    }

    public void reprice(BigDecimal newPrice) {
        if (newPrice == null || newPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException("Novo preço inválido");
        }
        this.price = newPrice.setScale(2, RoundingMode.HALF_UP);
        touch();
    }

    private void touch() {
        this.updatedAt = LocalDateTime.now();
    }

    // Getters/Setters mínimos + equals/hashCode por SKU
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSku() { return sku; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product p = (Product) o;
        return Objects.equals(sku, p.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }

    @Override
    public String toString() {
        return "Product{id=%d, sku='%s', name='%s', price=%s, qty=%d}".formatted(
                id, sku, name, price, quantity
        );
    }
}