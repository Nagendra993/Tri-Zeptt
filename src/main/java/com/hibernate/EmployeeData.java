package com.hibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import org.hibernate.query.Query;

public class EmployeeData {
    public static void main(String[] args) {
        // 1. Load configuration from hibernate.cfg.xml
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        // 2. Build SessionFactory and open a Session
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        
        Employee emp = session.get(Employee.class,new Integer(1));
        
        
        Query query = session.createQuery("From Employee where id=:employeeId");
        
        query.setParameter("employeeId", 2);       
        List<Employee> list=query.list();        
        
        for(Employee data:list) {
        	System.out.println(data);
        }
        
        System.out.println("Before hitting DB");
       // System.out.println(emp.getId());
        System.out.println("After hitting DB");
        
        session.close();
        factory.close();

        System.out.println("Employee record saved successfully!");
    }
}
