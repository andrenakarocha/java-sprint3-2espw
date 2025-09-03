package main.java.com.dasa.est.app;

import java.math.BigDecimal;

import main.java.com.dasa.est.domain.BusinessException;
import main.java.com.dasa.est.domain.Product;
import main.java.com.dasa.est.infra.DatabaseMigrator;
import main.java.com.dasa.est.infra.JdbcProductDAO;
import main.java.com.dasa.est.infra.ProductDAO;

public class Main {
    public static void main(String[] args) {
        // 1) sobe schema
        DatabaseMigrator.migrate();

        ProductDAO dao = new JdbcProductDAO();

        // 2) cria produto
        Product arroz = new Product("SKU-ARROZ-5KG", "Arroz 5kg", new BigDecimal("29.90"), 50);
        dao.create(arroz);
        System.out.println("Criado: " + arroz);

        // 3) regras de negócio
        arroz.addStock(20);
        arroz.applyDiscount(new BigDecimal("10")); // 10% off
        arroz.removeStock(15);
        System.out.println("Após operações - total em estoque: R$ " + arroz.totalValue());

        boolean baixo = arroz.isLowStock(60);
        System.out.println("Está com baixo estoque (<60)? " + baixo);

        // 4) persiste alterações
        dao.update(arroz);

        // 5) consulta
        var found = dao.findBySku("SKU-ARROZ-5KG").orElseThrow();
        System.out.println("Encontrado por SKU: " + found);

        // 6) lista
        System.out.println("Todos:");
        dao.findAll().forEach(System.out::println);

        // 7) delete (exemplo)
        // dao.deleteById(found.getId());
        // System.out.println("Deletado id " + found.getId());

        // 8) exemplo de erro de negócio
        try {
            arroz.removeStock(10_000);
        } catch (BusinessException ex) {
            System.out.println("Erro de negócio esperado: " + ex.getMessage());
        }

        System.out.println("Fim da PoC.");
    }
}