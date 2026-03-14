package com.product;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static final SessionFactory FACTORY = buildFactory();

    private static SessionFactory buildFactory() {
        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Product.class)
                    .buildSessionFactory();
        } catch (Exception e) {
            throw new ExceptionInInitializerError("SessionFactory init failed: " + e.getMessage());
        }
    }

    public static SessionFactory getFactory() {
        return FACTORY;
    }
}
