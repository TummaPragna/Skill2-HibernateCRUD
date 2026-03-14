package com.klu.Skill2_HibernateCRUD.crud;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.Skill2_HibernateCRUD.entity.Product;
import com.klu.Skill2_HibernateCRUD.util.HibernateUtil;

public class DeleteProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, 2);

        if(product != null) {
            session.delete(product);
        }

        tx.commit();
        session.close();

        System.out.println("Product deleted successfully");
    }
}