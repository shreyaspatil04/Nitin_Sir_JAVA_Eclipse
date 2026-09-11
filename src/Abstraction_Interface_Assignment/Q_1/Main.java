package Abstraction_Interface_Assignment.Q_1;
//Q.1
//----------------------------------------------------------------------------------------------------------
/*
* public abstract class Course
{
	public void start()
	{
		// start process
	}
	public abstract double getFee();
	public abstract void evaluate();
}

define child classes of above abstract class
	DACDBDACourse extends Course
	MSCitCourse extends Course

show late binding with the help of "perform()" method.
*/
public class Main {
	Course ref;
	 static void perform(Course ref) {
		 ref.start();
		System.out.println("Course fee :"+ref.getFee());
		 ref.evaluate();
	}
	 
public static void main(String[] args) {
	perform(new DACDBDACourse());
	//perform(new MSCitCourse());
  }
}


class DACDBDACourse extends Course{

	@Override
	public double getFee() {
		double fee = 148120.99;
		return fee;
	}

	@Override
	public void evaluate() {
		System.out.println("Evaluate DACDBDACourse");
		
	}

    	
}

class MSCitCourse extends Course{

	@Override
	public double getFee() {
		double fee = 18740.99;
		return fee;
	}

	@Override
	public void evaluate() {
		System.out.println("Evaluate DACDBDACourse");
		
		
	}
	
}
