package com.example.cruddemo;



import java.util.List;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.cruddemo.dao.StudentDAO;
import com.example.cruddemo.entity.Student;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}
	
	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO) {
		return runner -> {
			// createStudent(studentDAO);
			createMultipleStudents(studentDAO);
			
			// readStudent(studentDAO);
			
			// queryForStudents(studentDAO);
			
			// queryForStudentsByLastName(studentDAO);
			
			// updateStudent(studentDAO);
			
			// deleteStudent(studentDAO);
			// deleteAllStudents(studentDAO);
		};
	}

	private void deleteAllStudents(StudentDAO studentDAO) {
		System.out.println("deleting all student");
		int rowsDeleted = studentDAO.deleteAll();
		System.out.println("deleted row count: " + rowsDeleted);
		
	}

	private void deleteStudent(StudentDAO studentDAO) {
		int studentId = 4;
		System.out.println("deleting student id: " + studentId);
		studentDAO.delete(studentId);
		
	}

	private void updateStudent(StudentDAO studentDAO) {
		// retrieve student based on the id
		int studentId = 2;
		System.out.println("getting student with id: " + studentId);
		Student myStudent = studentDAO.findById(studentId);
		
		
		// change the first name
		System.out.println("updating student..");
		myStudent.setFirstName("Dulquer");
		
		//update
		studentDAO.update(myStudent);
		
		//display update
		System.out.println("update student: " + myStudent);
		
	}

	private void queryForStudentsByLastName(StudentDAO studentDAO) {
		// get list of students
		List<Student> theStudents = studentDAO.findByLastName("Pauly");
		
		
		//display list of students
		for (Student tempStudent : theStudents) {
			System.out.println(tempStudent);
		}
		
	}

	private void queryForStudents(StudentDAO studentDAO) {
		// get a list of students
		List<Student> theStudents = studentDAO.findAll();
		
		//display list
		for (Student tempStudent : theStudents) {
			System.out.println(tempStudent);
		}
		
		
	}

	private void readStudent(StudentDAO studentDAO) {
		// create obj
		
		System.out.println("creating a new student...");
		Student tempStudent = new Student("Sajal","Ali","sajal@gmail.com");
		
		//save
		
		System.out.println("saving student...");
		studentDAO.save(tempStudent);
		
		//display
		int theId = tempStudent.getId();
		System.out.println("saved student. Generated id: " + theId);
		
		//retrieve
		System.out.println("retrieving student with id: " + theId);
		Student myStudent = studentDAO.findById(theId);
		
		//display
		System.out.println("found the student: " + myStudent);
		
	}

	private void createMultipleStudents(StudentDAO studentDAO) {
		
		System.out.println("creating 3 student object...");
		Student tempStudent1 = new Student("Dulquer","Salmaan","dq@gmail.com");
		Student tempStudent2 = new Student("Bilal","Abbass","bilal@gmail.com");
		Student tempStudent3 = new Student("Tom","Holland","tom@gmail.com");
		
		System.out.println("saving the students...");
		studentDAO.save(tempStudent1);
		studentDAO.save(tempStudent2);
		studentDAO.save(tempStudent3);
		
	}

	private void createStudent(StudentDAO studentDAO) {
		// create student obj
		System.out.println("creating student object...");
		Student tempStudent = new Student("Nivin","Pauly","nivin@gmail.com");
		
		//save student obj
		
		System.out.println("saving ths student...");
		studentDAO.save(tempStudent);
		
		//display the id of saved student
		System.out.println("saved student. Generated id: " + tempStudent.getId());
		
	}
}
