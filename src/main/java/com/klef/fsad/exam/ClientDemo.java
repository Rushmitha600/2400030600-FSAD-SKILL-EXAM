package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Inventory.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = null;

        try 
        {
            tx = session.beginTransaction();

            // I. Insert Record
            Inventory inv = new Inventory(
                    "Laptop",
                    "Dell Laptop",
                    new Date(),
                    "Available"
            );

            session.save(inv);
            System.out.println("Record Inserted Successfully");

            tx.commit();

            // II. Delete Record by ID
            session = factory.openSession();
            tx = session.beginTransaction();

            Inventory obj = session.get(Inventory.class, inv.getId());

            if(obj != null)
            {
                session.delete(obj);
                System.out.println("Record Deleted Successfully");
            }

            tx.commit();
        } 
        catch (Exception e) 
        {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } 
        finally 
        {
            session.close();
            factory.close();
        }
    }
}