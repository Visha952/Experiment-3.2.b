package com.example.hibernate;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class StudentDAO {
 private SessionFactory factory = new Configuration()
         .configure("hibernate.cfg.xml")
         .addAnnotatedClass(Student.class)
         .buildSessionFactory();

 public void save(Student s){
     Session session = factory.openSession();
     session.beginTransaction();
     session.save(s);
     session.getTransaction().commit();
     session.close();
 }

 public List<Student> getAll(){
     Session session = factory.openSession();
     List<Student> list = session.createQuery("from Student").list();
     session.close();
     return list;
 }
}
