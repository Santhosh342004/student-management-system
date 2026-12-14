package com_qsp_app;

import com_qsp_dao.StudentDao;
import com_qsp_student.Student;

public class App {

	public static void main(String[] args) {
		 Student student = new Student();

	        student.setFirstName("Example");
	        student.setLastName("Student");
	        student.setEmail("student@example.com");
	        student.setPhone(0L);
	        student.setAge(22);
	        student.setGender("Male");
	        student.setCourse("Java Full Stack");
	        student.setDepartment("Computer Science");
	        student.setAddress("Example Address");
	        student.setCity("Example City");
	        student.setState("Example State");
	        student.setPincode("000000");
	        student.setPercentage(8.52);
	        student.setStatus("Active");

	        StudentDao dao = new StudentDao();
	        dao.saveStudent(student);
	        System.out.println("-----the student details are----");
	        dao.getAllStudents();
	}

}
