package com.hibernate;

import java.util.List;

import org.hibernate.Session;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;



public class EmployeeInsert {
	
	public static void main(String[] args) {
		Configuration config = new Configuration();
		config.configure("hibernate.cfg.xml");
		SessionFactory sf=config.buildSessionFactory();
		Session session=sf.openSession();
		Transaction trans=session.beginTransaction();
		
		//Employee emp1=session.get(Employee.class,1);
		
		
		Query query1 = session.createQuery("update Employee set name='Shilpa' where id=2");
		
		int executeUpdate = query1.executeUpdate();
		
		//List<Employee> list1=query1.list();
		System.out.println(executeUpdate);
		
		
		
		
		
		//emp1.setName("Shilpa");
		//session.update(emp1);
		//trans.commit();
		session.close();
		sf.close();
		System.out.println("Employee data updated successfullly");
		
	}

}
