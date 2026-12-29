package com.tka.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.tka.entity.Student;
import com.tka.util.HibernateUtil;

public class StudentDao {

	// CREATE - INSERT
	public String insertStudent(Student s) {

		Transaction tr = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tr = session.beginTransaction();

			session.persist(s);

			tr.commit();

			return "Student Inserted Successfully";

		} catch (Exception e) {

			if (tr != null && tr.isActive()) {
				tr.rollback();
			}

			e.printStackTrace();

			return "Student Insertion Failed";
		}
	}

	// READ - GET STUDENT BY ID
	public Student getStudentById(int id) {

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			Student s = session.get(Student.class, id);

			return s;

		} catch (Exception e) {

			e.printStackTrace();

			return null;
		}
	}

	// READ - GET ALL STUDENTS
	public List<Student> getAllStudents() {

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			List<Student> list = session.createQuery("FROM Student", Student.class).list();

			return list;

		} catch (Exception e) {

			e.printStackTrace();

			return null;
		}
	}

	// UPDATE
	public String updateStudent(Student s) {

		Transaction tr = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tr = session.beginTransaction();

			Student existingStudent = session.get(Student.class, s.getId());

			if (existingStudent == null) {
				return "Student Not Found";
			}

			existingStudent.setName(s.getName());
			existingStudent.setEmail(s.getEmail());
			existingStudent.setCourse(s.getCourse());

			tr.commit();

			return "Student Updated Successfully";

		} catch (Exception e) {

			if (tr != null && tr.isActive()) {
				tr.rollback();
			}

			e.printStackTrace();

			return "Student Update Failed";
		}
	}

	// DELETE
	public String deleteStudent(int id) {

		Transaction tr = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tr = session.beginTransaction();

			Student s = session.get(Student.class, id);

			if (s == null) {
				return "Student Not Found";
			}

			session.remove(s);

			tr.commit();

			return "Student Deleted Successfully";

		} catch (Exception e) {

			if (tr != null && tr.isActive()) {
				tr.rollback();
			}

			e.printStackTrace();

			return "Student Deletion Failed";
		}
	}
}