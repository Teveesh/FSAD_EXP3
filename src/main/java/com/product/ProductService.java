package com.product;

import java.util.List;

public class ProductService {
    private final ProductDAO dao = new ProductDAO();

    public void seedData() {
        dao.save(new Product("Laptop", "Gaming", 65000, 5));
        dao.save(new Product("Keyboard", "Mechanical", 3000, 15));
        dao.save(new Product("Mouse", "Wireless", 800, 25));
        dao.save(new Product("Monitor", "Electronics", 12000, 8));
        dao.save(new Product("Phone", "Electronics", 25000, 12));
        dao.save(new Product("Headset", "Accessories", 2000, 20));
        dao.save(new Product("Printer", "Office", 15000, 3));
    }

    public List<Product> listAll() {
        return dao.findAll();
    }

    public Product getById(int id) {
        return dao.findById(id);
    }

    public void add(Product p) {
        dao.save(p);
    }

    public void update(Product p) {
        dao.update(p);
    }

    public void delete(int id) {
        dao.deleteById(id);
    }
}
