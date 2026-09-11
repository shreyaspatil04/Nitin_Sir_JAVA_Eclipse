package Thread_Assignment.Q_4;
/*
 * 4)create 2 threads. Write a program which displays number 1 to 10 using class lock. 
[hint:- use "implements Runnable" and synchronized block]
 */


/*
// class lock - synchronized method... + static (is must)

public class Main implements Runnable{
	
	synchronized public static void disp() {
		for(int i=1; i<=10 ; i++) {
			System.out.println(Thread.currentThread().getName()+" - "+i);
		}
	}
	
	
	public void run(){
		disp();
	}
	
	public static void main(String[] args) {
		Main m1 = new Main();
		
		Thread t1 =  new Thread(m1);
		Thread t2 =  new Thread(m1);
		t1.start();
		t2.start();
		
	}
}

*/




/*
// class lock - synchronized block... + static (is must)   -- dont do this 

public class Main implements Runnable{
	
	static Class c;
	
	public static void disp() {
		
		synchronized(c) {
			
			for(int i=1; i<=10 ; i++) {
				System.out.println(Thread.currentThread().getName()+" - "+i);
			}
		}
	}
	
	public void run() {
		disp();
	}
	
	public static void main(String[] args) throws Exception {  // and throw exception
		
		c =  Class.forName("Thread_Assignment.Q_4.Main");   // this is extra step we have to do
		Main m1 = new Main();
		
		Thread t1 =  new Thread(m1);
		Thread t2 =  new Thread(m1);
		t1.start();
		t2.start();
	}
}
  
*/

public class Main implements Runnable{
	
	
		public void run() {
			
			synchronized(Thread_Assignment.Q_4.Main.class) {  // remember to add package name...
				for(int i=1; i<=10 ; i++) {
				System.out.println(Thread.currentThread().getName()+" - "+i);
				}
			}
			
		}
	
	public static void main(String[] args) {
		
		Main m1 = new Main();
		
		Thread t1 = new Thread(m1);
		Thread t2 = new Thread(m1);
		t1.start();
		t2.start();
		
	}
}
