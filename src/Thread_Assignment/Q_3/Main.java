package Thread_Assignment.Q_3;

/*
 * 3) create 3 threads in such a way that while one thread is executing,
 *  2 threads cannot interfere. they should display output "Exec  0" to "Exec 5".
 */


/*
// method synchronized...
public class Main implements Runnable{
	synchronized public void run() {
		for(int i =0 ; i<=5 ; i++) {
			System.out.println("Exec "+i);
		}
	}
	
	public static void main(String[] args) {
		
		Main m1 = new Main();
		
		Thread t1 = new Thread(m1);
		Thread t2 = new Thread(m1);
		Thread t3 = new Thread(m1);
		t1.start();
		t2.start();
		t3.start();
		
	}
}

*/



// Block synchronized...


public class Main implements Runnable{
	
	public void run(){
		
	synchronized(this) {
		for(int i =0 ; i<=5 ; i++) {
			System.out.println("Exec "+i);
		}
	  }
	}
	
	public static void main(String[] args) {
		Main m1 = new Main();
		
		Thread t1 = new Thread(m1);
		Thread t2 = new Thread(m1);
		Thread t3 = new Thread(m1);
		t1.start();
		t2.start();
		t3.start();
	}
}