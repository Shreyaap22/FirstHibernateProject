package com.dele.FirstHibernate;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the name, age, marks");
        sstudent st = new sstudent(sc.next(), sc.nextInt(), sc.nextInt());

        

        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");

        SessionFactory factory = configuration.buildSessionFactory();
        Session session = factory.openSession();

        Transaction trans = session.beginTransaction();

        session.persist(st);

        trans.commit();
        session.close();
        factory.close();

    }
}
