package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        // Insert Record using Persistent Object
        Service s = new Service(1,"Cleaning","2026-03-11","Pending","House cleaning service");
        session.save(s);

        System.out.println("Record Inserted Successfully");

        tx.commit();


        // Update using HQL with Named Parameters
        session = sf.openSession();
        tx = session.beginTransaction();

        String hql = "update Service set name=:n,status=:s where id=:i";

        Query query = session.createQuery(hql);

        query.setParameter("n","Repair Service");
        query.setParameter("s","Completed");
        query.setParameter("i",1);

        int r = query.executeUpdate();

        System.out.println("Records Updated = "+r);

        tx.commit();

        session.close();
        sf.close();
    }
}