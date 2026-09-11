package Day_9.Assignment_5;

public class Student {

	void setMarks(int marks) throws InvalidMarksException{
		
		if(marks < 0 || marks > 100) {
			throw new InvalidMarksException("Invalid marks. Must be between 0 and 100");
		}
		
		System.out.println("Marks accepted...");
	}
}
