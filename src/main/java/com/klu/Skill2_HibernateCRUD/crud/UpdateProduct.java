package com.klu.Skill2_HibernateCRUD.crud;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.Skill2_HibernateCRUD.entity.Product;
import com.klu.Skill2_HibernateCRUD.util.HibernateUtil;

public class UpdateProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, 1);

        if(product != null) {
            product.setPrice(70000);
            session.update(product);
        }

        tx.commit();
        session.close();

        System.out.println("Product updated successfully");
    }
}