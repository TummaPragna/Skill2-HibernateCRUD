package com.klu.Skill2_HibernateCRUD.crud;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.Skill2_HibernateCRUD.entity.Product;
import com.klu.Skill2_HibernateCRUD.util.HibernateUtil;

public class InsertProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "Electronics", 65000, 10);
        Product p2 = new Product("Phone", "Electronics", 30000, 15);
        Product p3 = new Product("Mouse", "Accessories", 800, 50);

        session.save(p1);
        session.save(p2);
        session.save(p3);

        tx.commit();
        session.close();

        System.out.println("Products inserted successfully");
    }
}