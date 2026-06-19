package com.example.employeedemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class EmployeeDAO {

    // Built once and reused for the whole application
	private static final SessionFactory sessionFactory;
	
	static {
		sessionFactory=Utility.getSessionFactory();
	}
	
	private Session getSession() {
		return sessionFactory.openSession();
	}

    // CREATE
    public void saveEmployee(Employee employee) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        session.persist(employee);
        tx.commit();
        session.close();
    }

    // READ ALL
    public List<Employee> getAllEmployees() {
        Session session = getSession();
        List<Employee> employees =
                session.createQuery("FROM Employee", Employee.class).list();
        session.close();
        return employees;
    }

    // READ ONE (used by update)
   // @SuppressWarnings("removal")
	public Employee getEmployee(int id) {
        Session session = getSession();
        Employee employee = session.find(Employee.class, id);
        session.close();
        return employee;
    }

    // UPDATE
    public void updateEmployee(Employee employee) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        session.merge(employee);
        tx.commit();
        session.close();
    }

    // DELETE
   // @SuppressWarnings("removal")
    public void deleteEmployee(int id) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        Employee employee = session.find(Employee.class, id);
        if (employee != null) {
            session.remove(employee);
        }
        tx.commit();
        session.close();
    }
}
