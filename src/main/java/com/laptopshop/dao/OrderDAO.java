package com.laptopshop.dao;

import com.laptopshop.entity.Order;
import com.laptopshop.entity.Customer;
import com.laptopshop.entity.Laptop;
import com.laptopshop.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class OrderDAO {
    private LaptopDAO laptopDAO = new LaptopDAO();  // Internal reference for stock updates

    // Place a new Order (includes stock validation and update)
    public void placeOrder(Order order) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            
            // Fetch entities to ensure they're managed by the session
            Customer customer = session.get(Customer.class, order.getCustomer().getId());
            Laptop laptop = session.get(Laptop.class, order.getLaptop().getId());
            
            if (customer == null || laptop == null) {
                System.out.println("Customer or Laptop not found!");
                return;
            }
            
            // Stock validation (business logic)
            if (laptop.getStock() < order.getQuantity()) {
                System.out.println("Insufficient stock! Available: " + laptop.getStock());
                return;
            }
            
            // Create and save the order
            Order newOrder = new Order(customer, laptop, order.getQuantity());
            session.save(newOrder);
            
            // Update stock in the same transaction
            int newStock = laptop.getStock() - order.getQuantity();
            laptop.setStock(newStock);
            session.update(laptop);
            
            tx.commit();
            double totalCost = order.getQuantity() * laptop.getPrice();
            System.out.println("Order placed successfully! Total Cost: $" + totalCost);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            System.out.println("Order placement failed!");
        }
    }
    
    // Get all Orders (with joined entity data)
    public List<Order> getAllOrders() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Order", Order.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Get Orders by Customer ID (using HQL join)
    public List<Order> getOrdersByCustomer(int customerId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Order WHERE customer.id = :customerId", Order.class)
                    .setParameter("customerId", customerId)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Get an Order by ID
    public Order getOrderById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Order.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}