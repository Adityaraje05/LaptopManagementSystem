package com.laptopshop;

import com.laptopshop.dao.CustomerDAO;
import com.laptopshop.dao.LaptopDAO;
import com.laptopshop.dao.OrderDAO;
import com.laptopshop.entity.Customer;
import com.laptopshop.entity.Laptop;
import com.laptopshop.entity.Order;

import java.util.List;
import java.util.Scanner;

public class MainApp {

    private static Scanner scanner = new Scanner(System.in);
    private static CustomerDAO customerDAO = new CustomerDAO();
    private static LaptopDAO laptopDAO = new LaptopDAO();
    private static OrderDAO orderDAO = new OrderDAO();

    public static void main(String[] args) {
        System.out.println("=== Laptop Shop Management System ===");

        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Manage Laptops");
            System.out.println("2. Manage Customers");
            System.out.println("3. Place Order");
            System.out.println("4. View All Orders");
            System.out.println("5. Search Laptops");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 : manageLaptops();
                case 2 : manageCustomers();
                case 3 : placeOrder();
                case 4 : viewAllOrders();
                case 5 : searchLaptops();
                case 6 : {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default : System.out.println("Invalid choice!");
            }
        }
    }

    // -------------------- LAPTOP MANAGEMENT --------------------
    private static void manageLaptops() {
        System.out.println("\nLaptop Menu:");
        System.out.println("1. Add Laptop");
        System.out.println("2. Update Laptop");
        System.out.println("3. Delete Laptop");
        System.out.println("4. View All Laptops");
        System.out.print("Enter choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 : {
                System.out.print("Brand: ");
                String brand = scanner.nextLine();
                System.out.print("Model: ");
                String model = scanner.nextLine();
                System.out.print("Price: ");
                double price = scanner.nextDouble();
                System.out.print("Stock: ");
                int stock = scanner.nextInt();
                laptopDAO.addLaptop(new Laptop(brand, model, price, stock));
            }
            case 2 : {
                System.out.print("Laptop ID to update: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                Laptop laptop = laptopDAO.getLaptopById(id);
                if (laptop != null) {
                    System.out.print("Brand (" + laptop.getBrand() + "): ");
                    String brand = scanner.nextLine();
                    if (!brand.isEmpty()) laptop.setBrand(brand);

                    System.out.print("Model (" + laptop.getModel() + "): ");
                    String model = scanner.nextLine();
                    if (!model.isEmpty()) laptop.setModel(model);

                    System.out.print("Price (" + laptop.getPrice() + "): ");
                    String priceStr = scanner.nextLine();
                    if (!priceStr.isEmpty()) laptop.setPrice(Double.parseDouble(priceStr));

                    System.out.print("Stock (" + laptop.getStock() + "): ");
                    String stockStr = scanner.nextLine();
                    if (!stockStr.isEmpty()) laptop.setStock(Integer.parseInt(stockStr));

                    laptopDAO.updateLaptop(laptop);
                } else System.out.println("Laptop not found!");
            }
            case 3 : {
                System.out.print("Laptop ID to delete: ");
                int id = scanner.nextInt();
                laptopDAO.deleteLaptop(id);
            }
            case 4 : {
                List<Laptop> laptops = laptopDAO.getAllLaptops();
                if (laptops.isEmpty()) System.out.println("No laptops available.");
                else laptops.forEach(l -> System.out.println(
                        l.getId() + " - " + l.getBrand() + " " + l.getModel() +
                        " | Price: $" + l.getPrice() + " | Stock: " + l.getStock()));
            }
            default : System.out.println("Invalid choice!");
        }
    }

    // -------------------- CUSTOMER MANAGEMENT --------------------
    private static void manageCustomers() {
        System.out.println("\nCustomer Menu:");
        System.out.println("1. Add Customer");
        System.out.println("2. Update Customer");
        System.out.println("3. Delete Customer");
        System.out.println("4. View All Customers");
        System.out.print("Enter choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 : {
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                System.out.print("Phone: ");
                String phone = scanner.nextLine();
                customerDAO.addCustomer(new Customer(name, email, phone));
            }
            case 2 : {
                System.out.print("Customer ID to update: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                Customer customer = customerDAO.getCustomerById(id);
                if (customer != null) {
                    System.out.print("Name (" + customer.getName() + "): ");
                    String name = scanner.nextLine();
                    if (!name.isEmpty()) customer.setName(name);

                    System.out.print("Email (" + customer.getEmail() + "): ");
                    String email = scanner.nextLine();
                    if (!email.isEmpty()) customer.setEmail(email);

                    System.out.print("Phone (" + customer.getPhone() + "): ");
                    String phone = scanner.nextLine();
                    if (!phone.isEmpty()) customer.setPhone(phone);

                    customerDAO.updateCustomer(customer);
                } else System.out.println("Customer not found!");
            }
            case 3 : {
                System.out.print("Customer ID to delete: ");
                int id = scanner.nextInt();
                customerDAO.deleteCustomer(id);
            }
            case 4 : {
                List<Customer> customers = customerDAO.getAllCustomers();
                if (customers.isEmpty()) System.out.println("No customers found.");
                else customers.forEach(c -> System.out.println(
                        c.getId() + " - " + c.getName() + " | Email: " + c.getEmail() + " | Phone: " + c.getPhone()));
            }
            default : System.out.println("Invalid choice!");
        }
    }

    // -------------------- PLACE ORDER --------------------
    private static void placeOrder() {
        System.out.print("Customer ID: ");
        int customerId = scanner.nextInt();
        Customer customer = customerDAO.getCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        System.out.print("Laptop ID: ");
        int laptopId = scanner.nextInt();
        Laptop laptop = laptopDAO.getLaptopById(laptopId);
        if (laptop == null) {
            System.out.println("Laptop not found!");
            return;
        }

        System.out.print("Quantity: ");
        int qty = scanner.nextInt();

        Order order = new Order(customer, laptop, qty);
        orderDAO.placeOrder(order);
    }

    // -------------------- VIEW ORDERS --------------------
    private static void viewAllOrders() {
        List<Order> orders = orderDAO.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
        } else {
            for (Order o : orders) {
                System.out.println("Order ID: " + o.getId() +
                        " | Customer: " + o.getCustomer().getName() +
                        " | Laptop: " + o.getLaptop().getBrand() + " " + o.getLaptop().getModel() +
                        " | Qty: " + o.getQuantity() +
                        " | Date: " + o.getOrderDate());
            }
        }
    }

    // -------------------- SEARCH LAPTOPS --------------------
    private static void searchLaptops() {
        System.out.print("Enter keyword (brand/model): ");
        String keyword = scanner.nextLine();
        List<Laptop> results = laptopDAO.searchLaptops(keyword);
        if (results.isEmpty()) System.out.println("No laptops found.");
        else results.forEach(l -> System.out.println(
                l.getId() + " - " + l.getBrand() + " " + l.getModel() +
                " | Price: $" + l.getPrice() + " | Stock: " + l.getStock()));
    }
}
