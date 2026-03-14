package com.product;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ProductDAO {

    public void save(Product product) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getFactory().openSession()) {
            tx = s.beginTransaction();
            s.save(product);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void update(Product product) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getFactory().openSession()) {
            tx = s.beginTransaction();
            s.update(product);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void deleteById(int id) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getFactory().openSession()) {
            tx = s.beginTransaction();
            Product p = s.get(Product.class, id);
            if (p != null) {
                s.delete(p);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public Product findById(int id) {
        try (Session s = HibernateUtil.getFactory().openSession()) {
            return s.get(Product.class, id);
        }
    }

    public List<Product> findAll() {
        try (Session s = HibernateUtil.getFactory().openSession()) {
            return s.createQuery("from Product", Product.class).list();
        }
    }
}
