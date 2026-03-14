package com.klu.Skill2_HibernateCRUD.crud;

import org.hibernate.Session;

import com.klu.Skill2_HibernateCRUD.entity.Product;
import com.klu.Skill2_HibernateCRUD.util.HibernateUtil;

public class GetProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Product product = session.get(Product.class, 1);

        if(product != null) {
            System.out.println("Product Name: " + product.getName());
            System.out.println("Price: " + product.getPrice());
        }

        session.close();
    }
}