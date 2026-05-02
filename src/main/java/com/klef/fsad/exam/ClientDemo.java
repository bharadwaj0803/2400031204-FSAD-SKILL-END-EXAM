package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // INSERT
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Hospital h = new Hospital("Apollo", "Multi-speciality Hospital", new Date(), "Active");
        session.save(h);

        tx.commit();
        System.out.println("Inserted ID: " + h.getId());
        session.close();

        // FETCH
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Hospital r = session2.get(Hospital.class, h.getId());

        if(r != null)
        {
            System.out.println("ID: " + r.getId());
            System.out.println("Name: " + r.getName());
            System.out.println("Status: " + r.getStatus());
        }

        session2.close();
    }
}