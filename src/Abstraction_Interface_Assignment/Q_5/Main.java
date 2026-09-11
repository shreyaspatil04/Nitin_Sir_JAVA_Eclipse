package Abstraction_Interface_Assignment.Q_5;

/*
 * public class Course
{
	public void start()
	{
	}
	public void stop()
	{
	}
}
now define 3 child classes 
	DACDBDACourse,MSCit and Basic

inside "DACDBDACourse" class define one more method "public void orientation()"

define one more class "CourseDemo" with main function.
inside main function
	create an array of "Course" of 3 elements.
store all the child classes objects. Traverse the array and invoke "start()" and "stop()" of all the objects. Also invoke "orientation()" method wherever object of "DACDBDACourse" is present.

 */
public class Main {

	public static void main(String[] args) {
		Course arr[] = new Course[3];
		
		arr[0]= new DACDBDACourse();
		arr[1]= new MSCit();
		arr[2]= new Basic();
		
		for(int i= 0 ; i < 3 ; i++) {
			arr[i].start();
			if(arr[i]  instanceof DACDBDACourse) {
				DACDBDACourse d1 = (DACDBDACourse)arr[i];
				d1.orientation();
			}
			
			if(arr[i] instanceof MSCit) {
				MSCit m1 = (MSCit)arr[i];
				m1.orientation();
			}
			
			if(arr[i] instanceof Basic) {
				Basic b1 = (Basic)arr[i];
				b1.orientation();
			}
			arr[i].stop();
		}
	}
}

class DACDBDACourse extends Course{
	public void orientation() {
		System.out.println("DBDA - Dac orientation course has started...");
	}
}

class MSCit extends Course{
	public void orientation() {
		System.out.println("MS-cit orientation has started...");
	}
}

class Basic extends Course{
	public void orientation() {
		System.out.println("Basic lec orientation has started...");
	}
}
