package Thread_Adv.Q_3;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

/*
 * create a multi-threaded application by using Thread pool and ReentrantLock (explicit locking).
 * create 2 threads. each thread should display characters from A to J. [ make sure while one thread 
 * executes , other thread should not interfere ]
 */

public class Main implements Runnable{
	
	public void disp() {
		
		for(char ch='A'; ch<='J'; ch++) {
			System.out.println(Thread.currentThread().getName()+" "+ch);
		}
	}
	
	
	ReentrantLock myLock = new ReentrantLock();
	
		public void run() {
		//	myLock.lock();
			
//			try {
//				disp();
//				
//			}finally {
//				
//				myLock.unlock();
//			   }
			
			myLock.lock();
			disp();
			myLock.unlock();
			
			
			}
			
	
	public static void main(String[] args) {
		
		ExecutorService exe = Executors.newFixedThreadPool(2);
		
		
		Main m1 = new Main();
		
		for(int i =0 ; i<2 ; i++) {
			exe.execute(m1);
		}
	}
}
