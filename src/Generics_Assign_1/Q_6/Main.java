package Generics_Assign_1.Q_6;
/*
 * Create a Student class with fields:

id (int)
name (String)
age (int)
marks (double)
Constructor & toString() method

Use an ArrayList<Student> to store student records.

Implement the following operations in the main function.

Add a student
Display all students
Search for a student by ID
 */

import java.util.*;

public class Main {
public static void main(String[] args) {
	List<Student> list = new ArrayList<Student>();
	
	Student s1 = new Student(11, 21, "Rahul", 89.90);
	Student s2 = new Student(21, 21, "Rahul", 79.90);
    Student s3 = new Student(31, 21, "Rahul", 69.90);
    Student s4 = new Student(41, 21, "Rahul", 59.90);
	
	list.add(s1);
	list.add(s2);
	list.add(s3);
	list.add(s4);
	
	for (Student s : list) {
		System.out.println(s);
	}
	
	System.out.println("Enter Id  : ");
	int S_id = 31;
	
	System.out.println();
	
	for (Student s : list) {
		if(S_id == s.get_id()) {
			System.out.println(s);
			break;
		}
	}
	
	
  }
}

class Student {
	private int id;
	private int age;
	private String name;
	private double marks;
	
	
	public Student(int id, int age, String name, double marks) {
		super();
		this.id = id;
		this.age = age;
		this.name = name;
		this.marks = marks;
	}
	
	public int get_id() {
		return id;
	}
	
	@Override
		public String toString() {
			// TODO Auto-generated method stub
			return "Id : "+id+
					"  Age : "+age+
					"  name : "+name+
					"  marks : "+marks;
					
		}
	
}
