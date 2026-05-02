package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo {

    private static SessionFactory factory;

    static {
        factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    }

    public static void insertDepartment() {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Department dept = new Department("IT", "Handles IT operations", new Date(), "Active");
        session.save(dept);

        tx.commit();
        session.close();
        System.out.println("Inserted: " + dept);
    }

    public static void deleteDepartment(int id) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Department dept = session.get(Department.class, id);
        if (dept != null) {
            session.delete(dept);
            System.out.println("Deleted Department with ID: " + id);
        } else {
            System.out.println("Department not found with ID: " + id);
        }

        tx.commit();
        session.close();
    }

    public static void updateDepartment(int id, String newName) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Department dept = session.get(Department.class, id);
        if (dept != null) {
            dept.setName(newName);
            session.update(dept);
            System.out.println("Updated Department: " + dept);
        } else {
            System.out.println("Department not found with ID: " + id);
        }

        tx.commit();
        session.close();
    }

    public static void fetchDepartment(int id) {
        Session session = factory.openSession();
        Department dept = session.get(Department.class, id);
        if (dept != null) {
            System.out.println("Fetched: " + dept);
        } else {
            System.out.println("Department not found with ID: " + id);
        }
        session.close();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Department Operations ---");
            System.out.println("1. Insert Department");
            System.out.println("2. Delete Department");
            System.out.println("3. Update Department");
            System.out.println("4. Fetch Department");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insertDepartment();
                    break;
                case 2:
                    System.out.print("Enter Department ID to delete: ");
                    int delId = sc.nextInt();
                    deleteDepartment(delId);
                    break;
                case 3:
                    System.out.print("Enter Department ID to update: ");
                    int updId = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter new Department Name: ");
                    String newName = sc.nextLine();
                    updateDepartment(updId, newName);
                    break;
                case 4:
                    System.out.print("Enter Department ID to fetch: ");
                    int fetchId = sc.nextInt();
                    fetchDepartment(fetchId);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    factory.close();
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
