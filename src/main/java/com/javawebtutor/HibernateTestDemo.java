package com.javawebtutor;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class HibernateTestDemo {
    /**
     * @param args
     */
    public static void main(String[] args)
    {
/* SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
  Session session = sessionFactory.openSession();*/
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
        Session session = sessionFactory.openSession();
        session.beginTransaction();

        Query<Student> query = session.getNamedQuery("findStudentByRollNumber");
        query.setParameter("rollNumber", 101);


        List<Student> students = query.list();
        for(Student student : students)
        {
            System.out.println(student);
        }
        session.getTransaction().commit();
        session.close();
    }
}