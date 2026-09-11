package Thread_Assignment.Q_5;

/*
 * 5) create 2 threads
	one thread will display 1 to 50
	second thread will display 50 to 1
     both the threads should start simultaneously.

 */
public class Main implements Runnable{
	
	public void disp() {
		
		synchronized(Thread_Assignment.Q_4.Main.class) {
		if(Thread.currentThread().getName().equalsIgnoreCase("first")) {
			
			for(int i = 1 ; i<= 50 ; i++) {
				System.out.println(Thread.currentThread().getName()+" - "+i);
			}
			
		}else if(Thread.currentThread().getName().equalsIgnoreCase("Second")) {
			for(int i = 50 ; i>= 1 ; i--) {
				System.out.println(Thread.currentThread().getName()+" - "+i);
			}
		}
	}
}
	
	
		public void run() {
			disp();
		}
	
	
	public static void main(String[] args) {
		Main m1 = new Main(); // for 1 to 50
		
		Main m2 = new Main(); // for 50 to 1
		
		Thread t1 = new Thread(m1,"First");
		Thread t2 = new Thread(m2,"Second");
		
		t1.start();
		t2.start();
		
	}
}
