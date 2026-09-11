package Day_7;



	/*
	public static void main(String[] args) {
		
		WindowGuiApp obj = new WindowGuiApp();
		
		obj.windowClosed();
		obj.mouseClicked();
		obj.mousePressed();
		obj.windowClosing();
	}
	
	
	package Day_7;

public interface MouseHandler {
	void mouseClicked();
	void mousePressed();
	void mouseReleased();
}




package Day_7;

public interface WindowHandler {
	void windowClosing();
	void windowClosed();
}




package Day_7;

public class WindowGuiApp implements MouseHandler,WindowHandler{

	@Override
	public void windowClosing() {
		System.out.println("1");
	}

	@Override
	public void windowClosed() {
		System.out.println("2");
		
	}

	@Override
	public void mouseClicked() {
		System.out.println("3");
		
	}

	@Override
	public void mousePressed() {
		System.out.println("4");
		
	}

	@Override
	public void mouseReleased() {
		System.out.println("5");
		
	}

}





	
	*/
	
	
	
	
	
	
	
	
	
	
	
	// 3rd question....
	/*
	on the developer side create following interface:
		create necessary jar file and documentation

	interface Vehicle { 
	      
	    // all are the abstract methods. 
	    void changeGear(int a); 
	    void speedUp(int a); 
	    void applyBrakes(int a); 
	} 


	on the client side define following classes:

	class FourWheeler implements Vehicle
	{
		public void changeGear(int a)
		{
			// how to change gear in FourWheeler
		}
		public void speedUp(int a)
		{
			// how to speed up FourWheeler
		}
		public void applyBrakes(int a)
		{
			// how to apply brakes of FourWheeler
		}
	}


	class TwoWheeler implements Vehicle
	{
		public void changeGear(int a)
		{
			// how to change gear in TwoWheeler
		}
		public void speedUp(int a)
		{
			// how to speed up TwoWheeler
		}
		public void applyBrakes(int a)
		{
			// how to apply brakes of TwoWheeler
		}
	}

	create one more class "Demo" with
		main and static perform method
	while calling perform pass any implementation of "Vehicle" and invoke the methods polymorphically.



}

*/

public class main {
	
	private Vehicle ref;
	
	public static void Demo(Vehicle ref) {
		ref.applyBrakes(0);
		ref.changeGear(2);
		ref.speedUp(40);
	}
	
	public static void main(String[] args) {
		Demo(new TwoWheeler());
		Demo(new FourWheeler());
	}
}
