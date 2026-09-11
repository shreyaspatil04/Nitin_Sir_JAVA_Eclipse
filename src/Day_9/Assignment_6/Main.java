package Day_9.Assignment_6;

import java.util.Scanner;

/*
 * Assignment 6 — Exception in Constructor
Define exception class
Define exception class InvalidStudentAgeException
(InvalidStudentAgeException.java)
This should be a checked exception.

Define a class
Define class Student
(Student.java)
In this class define a constructor:
Student(String name, int age)
Instructions:
• Age should be between 18 and 60
• If age is outside this range, raise InvalidStudentAgeException with message:
Invalid student age
• If age is valid print:
Student created successfully
• The constructor should declare the exception using throws
• The constructor should not handle the exception.

Define main class
Define class StudentApp
(StudentApp.java)
In this class:
• Accept student name and age from user
• Create object of Student class
• Handle the exception using try–catch block.

 */

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter student Name :");
		String name = sc.nextLine();
		
		System.out.println("Enter age :");
		int age = sc.nextInt();
		
		
		try {
			Student s1 = new Student(name,age);
			
		}catch(InvalidStudentAgeException e) {
			System.out.println(e);
		}
	}
}
