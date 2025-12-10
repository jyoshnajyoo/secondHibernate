package com.kodnest.secondHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	
    	//load the driver to the file
    	Configuration configuration = new Configuration();
    	configuration.configure("hibernate.cfg.xml");
    	
    	//create session factory
    	SessionFactory factory = configuration.buildSessionFactory();
    	
    	//open session
    	 Session session=factory.openSession();
    	 
    	//begin transaction
    	Transaction transaction=session.beginTransaction();
    	
    	//perform operation
    	Student ref = session.find(Student.class, 3);
    	if (ref != null) {
    		System.out.println(ref.id+" "+ref.name+" "+ref.marks+" "+ref.email);
    	} else {
    		System.out.println("Student not found");
    	}
    
    	
    	//commit transaction
    	transaction.commit();
    	
    	//close session and session 
    	factory.close();
    	session.close();
    	
    	
    	
    	
    }
}
