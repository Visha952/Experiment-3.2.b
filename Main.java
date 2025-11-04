package com.example.hibernate;

public class Main {
 public static void main(String[] args) {
     StudentDAO dao = new StudentDAO();

     Student s = new Student();
     s.setName("Vishal");
     s.setEmail("vishal@example.com");
     dao.save(s);

     dao.getAll().forEach(st ->
         System.out.println(st.getId() + " - " + st.getName() + " - " + st.getEmail()));
 }
}
