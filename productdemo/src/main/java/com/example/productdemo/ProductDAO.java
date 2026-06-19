package com.example.productdemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class ProductDAO {

    // Built once and reused for the whole application
	private static final SessionFactory sessionFactory;
	
	static {
		sessionFactory=Utility.getSessionFactory();
	}
	
	private Session getSession() {
		return sessionFactory.openSession();
	}

    // CREATE
    public void saveProduct(Product product) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        session.persist(product);
        tx.commit();
        session.close();
    }

    // READ ALL
    public List<Product> getAllProducts() {
        Session session = getSession();
        List<Product> products =
                session.createQuery("FROM Product", Product.class).list();
        session.close();
        return products;
    }

    // READ ONE (used by update)
   // @SuppressWarnings("removal")
	public Product getProduct(int id) {
        Session session = getSession();
        Product product = session.find(Product.class, id);
        session.close();
        return product;
    }

    // UPDATE
    public void updateProduct(Product product) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        session.merge(product);
        tx.commit();
        session.close();
    }

    // DELETE
   // @SuppressWarnings("removal")
    public void deleteProduct(int id) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        Product product = session.find(Product.class, id);
        if (product != null) {
            session.remove(product);
        }
        tx.commit();
        session.close();
    }
}
