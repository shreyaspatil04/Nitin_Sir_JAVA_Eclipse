package Day_9.Assignment_5;

import java.util.Scanner;



/*
 * Assignment 5 — Marks Validation (Checked Exception)
Define exception class
Define exception class InvalidMarksException
(InvalidMarksException.java)
This should be a checked exception.

Define a class
Define class Student
(Student.java)
In this class define method:
void setMarks(int marks)
Instructions:
• Marks should be between 0 and 100
• If marks are outside this range, raise exception with message:
Invalid marks. Must be between 0 and 100
• If marks are valid print:
Marks accepted
• This method should declare the exception using throws
• This method should not handle the exception.

Define main class
Define class StudentApp
(StudentApp.java)
In this class:
• Accept marks from user
• Call setMarks() method
• Handle the exception using try–catch.

 */


public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter marks : ");
		int marks = sc.nextInt();
		
		Student s1 = new Student();
		
		try {
			s1.setMarks(marks);
		}catch(InvalidMarksException e) {
			System.out.println(e);
		}
	}
}
