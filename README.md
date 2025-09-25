# Laptop Management System

A Java-based desktop application that manages laptops, customers, and orders.  
Built with **Hibernate ORM** for database handling, **MySQL** for storage, and **Maven** for dependency management.

## 🚀 Features
- Manage **Customers, Laptops, and Orders**
- CRUD operations with Hibernate ORM
- Auto table creation using Hibernate `hbm2ddl.auto`
- MySQL database integration
- Maven for project management

## 🛠️ Technologies Used
- Java 23
- Hibernate 5
- MySQL 8
- Maven
- JDBC

## 📂 Project Structure
- `entity` → Hibernate entity classes
- `dao` → Data access objects for database operations
- `util` → Hibernate utility for SessionFactory
- `MainApp` → Entry point of the project

## ⚡ How to Run
1. Clone the repository  
   ```bash
   git clone https://github.com/your-username/laptop-management-system.git
2. Import the project into Eclipse/STS/IntelliJ
3. Update hibernate.cfg.xml with your DB username & password
4. Run MainApp.java
