package Thread_Adv.Q_2;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 *  
2) create a multi-threaded application by using Thread pool.create 2 threads.
 each thread should display numbers from 1 to 10. [ make sure while one thread executes ,
  other thread should not interfere ]
Also when first thread displays nos. from 1 to 5 it should released the lock and allow 
other thread to display nos. from 1 to 5 and then previous thread will display nos. from 6 to 10
 and so on.
 */
public class Main implements Runnable{
	
	public synchronized void disp() {
		
		for(int i = 1 ; i<=10 ; i++ ) {
			
			if(i==6) {
				try {
					wait();
				}catch(InterruptedException e) {
					System.out.println(e);
				}
			}
			System.out.println(Thread.currentThread().getName()+" "+i);
			
			notifyAll();
		}
	}

		public void run() {
			disp();
		}
	
public static void main(String[] args) {
	
	ExecutorService exe = Executors.newFixedThreadPool(2);
	Main m = new Main();
	
	for(int i = 0 ; i<2 ; i++) {
		exe.execute(m);
	}
	
	System.out.println("Done...");
	exe.shutdown();
 }

 

}
