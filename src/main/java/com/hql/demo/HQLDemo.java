package com.hql.demo;

import org.hibernate.Session;
import org.hibernate.query.Query;
import com.hql.entity.Product;
import com.hql.util.HibernateUtil;
import java.util.List;

public class HQLDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery("FROM Product p ORDER BY p.price ASC", Product.class);

        List<Product> list = q.list();

        for(Product p : list){
            System.out.println(p);
        }

        session.close();
    }
}