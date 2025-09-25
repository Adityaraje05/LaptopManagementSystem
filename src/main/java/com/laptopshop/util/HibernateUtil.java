package com.laptopshop.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            // Loads hibernate.cfg.xml from classpath
            return new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
    public static void main(String[] args) {
        try {
            SessionFactory factory = HibernateUtil.getSessionFactory();
            System.out.println("SUCCESS: SessionFactory created!");
            factory.openSession().close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    
    }
}
