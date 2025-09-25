package com.laptopshop.dao;

import com.laptopshop.entity.Laptop;
import com.laptopshop.util.HibernateUtil;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Collections;
import java.util.List;

public class LaptopDAO {
    
    // Add a new Laptop
    public void addLaptop(Laptop laptop) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(laptop);
            tx.commit();
            System.out.println("Laptop added successfully!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
    
    // Update an existing Laptop
    public void updateLaptop(Laptop laptop) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(laptop);
            tx.commit();
            System.out.println("Laptop updated successfully!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
    
    // Delete a Laptop by ID
    public void deleteLaptop(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Laptop laptop = session.get(Laptop.class, id);
            if (laptop != null) {
                session.delete(laptop);
                tx.commit();
                System.out.println("Laptop deleted successfully!");
            } else {
                System.out.println("Laptop not found!");
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
    
    // Get all Laptops
    public List<Laptop> getAllLaptops() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Laptop", Laptop.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Get a Laptop by ID
    public Laptop getLaptopById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Laptop.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Search Laptops by Brand (using HQL)
    public List<Laptop> searchByBrand(String brand) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Laptop WHERE brand = :brand", Laptop.class)
                    .setParameter("brand", brand)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Search Laptops by Price Range (using HQL)
    public List<Laptop> searchByPriceRange(double minPrice, double maxPrice) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Laptop WHERE price BETWEEN :min AND :max", Laptop.class)
                    .setParameter("min", minPrice)
                    .setParameter("max", maxPrice)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Update Stock for a Laptop (used after placing an order)
    public void updateStock(int laptopId, int newStock) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Laptop laptop = session.get(Laptop.class, laptopId);
            if (laptop != null) {
                laptop.setStock(newStock);
                session.update(laptop);
                tx.commit();
                System.out.println("Stock updated successfully!");
            } else {
                System.out.println("Laptop not found for stock update!");
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public List<Laptop> searchLaptops(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Laptop l WHERE LOWER(l.brand) LIKE :kw OR LOWER(l.model) LIKE :kw";
            return session.createQuery(hql, Laptop.class)
                          .setParameter("kw", "%" + keyword.toLowerCase() + "%")
                          .list();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

}