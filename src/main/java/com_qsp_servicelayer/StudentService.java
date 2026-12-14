package com_qsp_servicelayer;

import com_qsp_dao.StudentDao;
import com_qsp_student.Student;

public class StudentService {

	private StudentDao dao = new StudentDao();

	private boolean validateStudent(Student student) {

		// First Name
		if (student.getFirstName() == null || student.getFirstName().trim().isEmpty()) {
			System.out.println("First Name cannot be empty.");
			return false;
		}

		// Last Name
		if (student.getLastName() == null || student.getLastName().trim().isEmpty()) {
			System.out.println("Last Name cannot be empty.");
			return false;
		}

		// Age
		if (student.getAge() <= 0 || student.getAge() > 100) {
			System.out.println("Invalid Age.");
			return false;
		}

		// Email
		if (!student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
			System.out.println("Invalid Email.");
			return false;
		}

		// Phone Number
		if (!String.valueOf(student.getPhone()).matches("\\d{10}")) {
			System.out.println("Phone number must contain exactly 10 digits.");
			return false;
		}

		// Percentage
		if (student.getPercentage() < 0 || student.getPercentage() > 100) {
			System.out.println("Percentage should be between 0 and 100.");
			return false;
		}

		// Course
		if (student.getCourse() == null || student.getCourse().trim().isEmpty()) {
			System.out.println("Course cannot be empty.");
			return false;
		}

		// Department
		if (student.getDepartment() == null || student.getDepartment().trim().isEmpty()) {
			System.out.println("Department cannot be empty.");
			return false;
		}

		return true;
	}

	public void saveStudent(Student student) {

		if (!validateStudent(student)) {
			return;
		}

		dao.saveStudent(student);
	}

	public void getAllStudents() {

		dao.getAllStudents();
	}

	public void getStudentById(int id) {

		dao.getStudentById(id);
	}

	public void updateStudent(int id, Student student) {

		if (!validateStudent(student)) {
			return;
		}

		dao.updateStudent(id, student);
	}

	public void deleteStudent(int deleteId) {

		dao.deleteStudent(deleteId);
	}

}