package com.example.studentdemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class StudentDAO {

    // Built once and reused for the whole application
	private static final SessionFactory sessionFactory;
	
	static {
		sessionFactory=Utility.getSessionFactory();
	}
	
	private Session getSession() {
		return sessionFactory.openSession();
	}

    // CREATE
    public void saveStudent(Student student) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        session.persist(student);
        tx.commit();
        session.close();
    }

    // READ ALL
    public List<Student> getAllStudents() {
        Session session = getSession();
        List<Student> students =
                session.createQuery("FROM Student", Student.class).list();
        session.close();
        return students;
    }

    // READ ONE (used by update)
   // @SuppressWarnings("removal")
	public Student getStudent(int id) {
        Session session = getSession();
        Student student = session.find(Student.class, id);
        session.close();
        return student;
    }

    // UPDATE
    public void updateStudent(Student student) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        session.merge(student);
        tx.commit();
        session.close();
    }

    // DELETE
   // @SuppressWarnings("removal")
    public void deleteStudent(int id) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        Student student = session.find(Student.class, id);
        if (student != null) {
            session.remove(student);
        }
        tx.commit();
        session.close();
    }
}
