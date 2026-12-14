package com_qsp_controller;

import java.util.Scanner;

import com_qsp_dao.StudentDao;
import com_qsp_servicelayer.StudentService;
import com_qsp_student.Student;

public class StudentController {
	
	public static Student readStudentDetails(Scanner sc) {

	    Student student = new Student();

	    sc.nextLine();

	    System.out.print("Enter First Name: ");
	    student.setFirstName(sc.nextLine());

	    System.out.print("Enter Last Name: ");
	    student.setLastName(sc.nextLine());

	    System.out.print("Enter Email: ");
	    student.setEmail(sc.nextLine());

	    System.out.print("Enter Phone: ");
	    student.setPhone(sc.nextLong());

	    System.out.print("Enter Age: ");
	    student.setAge(sc.nextInt());

	    sc.nextLine();

	    System.out.print("Enter Gender: ");
	    student.setGender(sc.nextLine());

	    System.out.print("Enter Course: ");
	    student.setCourse(sc.nextLine());

	    System.out.print("Enter Department: ");
	    student.setDepartment(sc.nextLine());

	    System.out.print("Enter Address: ");
	    student.setAddress(sc.nextLine());

	    System.out.print("Enter City: ");
	    student.setCity(sc.nextLine());

	    System.out.print("Enter State: ");
	    student.setState(sc.nextLine());

	    System.out.print("Enter Pincode: ");
	    student.setPincode(sc.nextLine());

	    System.out.print("Enter Percentage: ");
	    student.setPercentage(sc.nextDouble());

	    sc.nextLine();

	    System.out.print("Enter Status: ");
	    student.setStatus(sc.nextLine());

	    return student;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StudentService service = new StudentService();

		while (true) {

		    System.out.println("_________STUDENT MANAGEMENT DETAILS ARE_____________");
		    System.out.println("1. Add Student");
		    System.out.println("2. View All Students");
		    System.out.println("3. Search Student");
		    System.out.println("4. Update Student");
		    System.out.println("5. Delete Student");
		    System.out.println("6. Exit");

		    System.out.print("Enter your choice: ");
		    int choice = sc.nextInt();

		switch (choice) {
		case 1:
			Student student = readStudentDetails(sc);
			service.saveStudent(student);

			break;
		case 2:
			service.getAllStudents();
			break;

		case 3:

			System.out.print("Enter Student ID: ");
			int id = sc.nextInt();
			service.getStudentById(id);
			break;
			
		case 4:

		    System.out.print("Enter Student ID to Update: ");
		    int updateId = sc.nextInt();

		    Student updatedStudent = readStudentDetails(sc);

		    service.updateStudent(updateId, updatedStudent);

		    break;
		case 5:

			System.out.print("Enter Student ID to Delete: ");
			int deleteId = sc.nextInt();

			service.deleteStudent(deleteId);

			break;

		case 6:
			System.out.println("Thank You!");
			return;

		default:
			System.out.println("Invalid Choice");
		}
		System.out.print("\nDo you want to continue? (Y/N): ");
		char c = sc.next().charAt(0);

		if (c == 'N' || c == 'n') {
		    System.out.println("Thank You!");
		    sc.close();
		    break;
		}
	}

	}}
