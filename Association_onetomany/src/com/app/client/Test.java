package com.app.client;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;

import com.app.config.HibernateUtil;
import com.app.model.Department;
import com.app.model.Employee;



public class Test {
	
	public static void main(String[] args) {
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		
		Department dev = new Department();
		dev.setDid(101);
		dev.setDname("Develoment");
		
		Department testing = new Department();
		testing.setDid(102);
		testing.setDname("Testing");
		
		Department prod = new Department();
		prod.setDid(103);
		prod.setDname("Devops");
		
		
		List <Department> list = new ArrayList<Department>();
		list.add(dev);
		list.add(testing);
		list.add(prod);
		
		Employee emp =new Employee();
		emp.setName("AAA");
		emp.setDep(list);
		
		session.persist(emp);
		
		session.beginTransaction().commit();
		session.close();
		System.out.println("data saved");
		
		
		
		
	}

}
