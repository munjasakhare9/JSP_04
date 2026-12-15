package com.demo.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.demo.model.Student;
import com.demo.util.HBUtils;

public class StudentDao {

	private Session session = HBUtils.sf.openSession();
	private Transaction tx = session.beginTransaction();

	private void closeConnection(Transaction tx, Session session) {
		tx.commit();
		session.close();
	}

	public int insertStudent(Student s) {
		int check = (int) session.save(s);
		closeConnection(tx, session);
		return check;
	}

	public int deleteStudentById(int id) {
		int check = session.createQuery("delete from Student where id=:a").setParameter("a", id).executeUpdate();
		closeConnection(tx, session);
		return check;
	}

	public List<Student> displayAll() {
		List<Student> lstStudent = session.createQuery("from Student", Student.class).list();
		closeConnection(tx, session);
		return lstStudent;
	}
}
