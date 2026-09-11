package Day_9.Assignment_6;

public class Student {

	Student(String name, int age) throws InvalidStudentAgeException{
		if(age < 18 || age> 60) {
			throw new InvalidStudentAgeException("Invalid student age");
		}
		
		System.out.println("Student created successfully..");
	}
}
