package com_qsp_dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;

import com_qsp_student.Student;
import com_qsp_util.PersistenceUtil;


public class StudentDao {

	public boolean emailExists(String email) {

	    TypedQuery<Long> query = entityManager.createQuery(
	            "SELECT COUNT(s) FROM Student s WHERE s.email = :email", Long.class);

	    query.setParameter("email", email);

	    return query.getSingleResult() > 0;
	}
	  private EntityManager entityManager = PersistenceUtil.getEntityManager();
	  
	  
	  public void saveStudent(Student student) {

		    EntityTransaction transaction = entityManager.getTransaction();

		    transaction.begin();

		    entityManager.persist(student);

		    transaction.commit();

		    System.out.println("Student saved successfully.");

		}
	  
	  public void getAllStudents() {
		  TypedQuery<Student> query = entityManager.createQuery(
			        "SELECT s FROM Student s", Student.class); 
		  /*
		   * retrives the data typed query returns objects from directly student
		   * class we need not to do the typecasting
		   */
		List<Student> students =query.getResultList();
		for (Student student : students) {
			System.out.println(student);
			
		}

	  }
	  public void getStudentByEmail(String email) {

		    TypedQuery<Student> query = entityManager.createQuery(
		            "SELECT s FROM Student s WHERE s.email = :email", Student.class);

		    query.setParameter("email", email);

		    try {
		        Student student = query.getSingleResult();
		        System.out.println(student);
		    } catch (Exception e) {
		        System.out.println("Student not found.");
		    }
		}
	  
	  public void updateStudent(int id, Student updatedStudent) {
		  
		  Student existingStudent = entityManager.find(Student.class, id);

		  if (existingStudent != null) {

		      EntityTransaction transaction = entityManager.getTransaction();
		      transaction.begin();

		      existingStudent.setFirstName(updatedStudent.getFirstName());
		      existingStudent.setLastName(updatedStudent.getLastName());
		      existingStudent.setEmail(updatedStudent.getEmail());
		      existingStudent.setPhone(updatedStudent.getPhone());
		      existingStudent.setAge(updatedStudent.getAge());
		      existingStudent.setGender(updatedStudent.getGender());
		      existingStudent.setCourse(updatedStudent.getCourse());
		      existingStudent.setDepartment(updatedStudent.getDepartment());
		      existingStudent.setAddress(updatedStudent.getAddress());
		      existingStudent.setCity(updatedStudent.getCity());
		      existingStudent.setState(updatedStudent.getState());
		      existingStudent.setPincode(updatedStudent.getPincode());
		      existingStudent.setPercentage(updatedStudent.getPercentage());
		      existingStudent.setStatus(updatedStudent.getStatus());

		      transaction.commit();

		      System.out.println("Student updated successfully.");

		  } else {
		      System.out.println("Student not found.");
		  }

	  }
	  
	  public void deleteStudent(int id) {

		    Student student = entityManager.find(Student.class, id);

		    if (student != null) {

		        EntityTransaction transaction = entityManager.getTransaction();

		        transaction.begin();

		        entityManager.remove(student);

		        transaction.commit();

		        System.out.println("Student deleted successfully.");

		    } else {
		        System.out.println("Student not found.");
		    }
		}
	  
	  public void getStudentById(int id) {

		    Student student = entityManager.find(Student.class, id);

		    if (student != null) {
		        System.out.println(student);
		    } else {
		        System.out.println("Student not found.");
		    }
		}
	  
}
