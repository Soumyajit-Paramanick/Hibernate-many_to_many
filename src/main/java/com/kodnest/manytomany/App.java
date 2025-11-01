package com.kodnest.manytomany;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	 Configuration configuration = new Configuration();
         configuration.configure("hibernate.cfg.xml");
         SessionFactory factory = configuration.buildSessionFactory();
         Session session = factory.openSession();
         Transaction transaction = session.beginTransaction();
         
         Course course1 = new Course();
         course1.setName("Java");
         Course course2 = new Course();
         course2.setName("Python");

         Kodstudent kodstudent = new Kodstudent();
         kodstudent.setName("Kajol");
         kodstudent.setEmail("kajol@kodnest.com");
         kodstudent.setPhone(8899);
         ArrayList<Course> al = new ArrayList<Course>();
         al.add(course1);
         al.add(course2);
         kodstudent.setAl(al);
         
         course1.setKodstudent(kodstudent);
         course2.setKodstudent(kodstudent);
         
         session.persist(kodstudent);
         transaction.commit();
         session.close();
         factory.close();
         
    }
}
