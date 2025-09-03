package test.java.com.dasa.est;

import java.math.BigDecimal;

import main.java.com.dasa.est.domain.BusinessException;
import main.java.com.dasa.est.domain.Product;

public class TestesProduto {
    public static void main(String[] args) {
        Product p = new Product("SKU-TESTE", "Produto Teste", new BigDecimal("100.00"), 10);

        // addStock
        p.addStock(5);
        assertTrue(p.getQuantity() == 15, "addStock falhou");

        // removeStock
        p.removeStock(3);
        assertTrue(p.getQuantity() == 12, "removeStock falhou");

        // applyDiscount 20%
        p.applyDiscount(new BigDecimal("20"));
        assertTrue(p.getPrice().compareTo(new BigDecimal("80.00")) == 0, "applyDiscount falhou");

        // isLowStock
        assertTrue(p.isLowStock(20), "isLowStock deveria ser true para min=20");

        // erro esperado
        try {
            p.removeStock(1000);
            fail("Deveria ter lançado BusinessException (estoque insuficiente)");
        } catch (BusinessException expected) {
            // ok
        }

        System.out.println("Todos os testes passaram.");
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    private static void fail(String msg) {
        throw new AssertionError(msg);
    }
}