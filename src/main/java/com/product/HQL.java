package com.product;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class HQL {
    public static void main(String[] args) {
        Session s = HibernateUtil.getFactory().openSession();

        Query<Product> q = s.createQuery("from Product", Product.class);
        List<Product> products = q.list();

        for (Product p : products) {
            System.out.println(p.getName() + " | " + p.getCategory() + " | " + p.getPrice() + " | " + p.getQuantity());
        }

        s.close();
    }
}
