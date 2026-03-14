package com.product;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class HQLExamples {
    public static void main(String[] args) {
        try (Session s = HibernateUtil.getFactory().openSession()) {
            Query<Product> q1 = s.createQuery("from Product where price > :minPrice", Product.class);
            q1.setParameter("minPrice", 5000.0);
            List<Product> expensive = q1.list();
            System.out.println("Products with price > 5000:");
            print(expensive);

            Query<Product> q2 = s.createQuery("from Product where category = :cat order by price desc", Product.class);
            q2.setParameter("cat", "Electronics");
            List<Product> electronics = q2.list();
            System.out.println("\nElectronics (sorted by price desc):");
            print(electronics);

            Query<Long> q3 = s.createQuery("select count(p) from Product p", Long.class);
            Long count = q3.uniqueResult();
            System.out.println("\nTotal products: " + count);

            Query<Object[]> q4 = s.createQuery(
                    "select p.category, avg(p.price) from Product p group by p.category",
                    Object[].class
            );
            List<Object[]> avgByCategory = q4.list();
            System.out.println("\nAverage price by category:");
            for (Object[] row : avgByCategory) {
                System.out.println(row[0] + " -> " + row[1]);
            }
        }
    }

    private static void print(List<Product> list) {
        for (Product p : list) {
            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getCategory() + " | " + p.getPrice() + " | " + p.getQuantity());
        }
    }
}
