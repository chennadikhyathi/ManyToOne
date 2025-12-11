package com.kodnest.ManyToOne;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Department Name:");
        String depname = sc.next();

        Department dept = new Department(depname);

        System.out.println("Enter number of employees:");
        int n = sc.nextInt();

        List<EmployeeDetails> empList = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter employee " + i + " name:");
            String name = sc.next();

            EmployeeDetails emp = new EmployeeDetails(name);
            emp.setDepartment(dept);   // IMPORTANT
            empList.add(emp);
        }

        dept.setEmployees(empList);

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        session.persist(dept);  // will save employees also (cascade)

        tx.commit();
        session.close();
        factory.close();
        sc.close();

        System.out.println("Data Saved Successfully!");
    }
}
