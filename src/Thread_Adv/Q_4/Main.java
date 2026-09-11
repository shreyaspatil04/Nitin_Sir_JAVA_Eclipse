package Thread_Adv.Q_4;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/*
 * 4) create a multi-threaded application by using Thread pool and ReentrantLock.create 2 threads. 
 * each thread should display numbers from 1 to 10. [ make sure while one thread executes , 
 * other thread should not interfere ]
Also when first thread displays nos. from 1 to 5 it should released the lock and allow other
 thread to display nos. from 1 to 5 and then previous thread will display nos. from 6 to 10 and so on.
 */


public class Main implements Runnable{
	
	ReentrantLock mylock = new ReentrantLock();
	Condition c = mylock.newCondition();
	
	public void disp() {
		for(int i = 1 ; i<=10; i++) {
		   if(i==6) {
			   try {
				   c.await();
			   }catch(InterruptedException e) {
				   System.out.println(e);
			   }
			   
			}
		   System.out.println(Thread.currentThread().getName()+" "+i);
           c.signalAll();
	   }
	}
	
		public void run() {
		 	mylock.lock();
		 	disp();
		 	mylock.unlock();
		 		
		 	}
		
		
	public static void main(String[] args) {
		Main m1 = new Main();
		
		Thread t1 = new Thread(m1);
		Thread t2 = new Thread(m1);
		
		t1.start();
		t2.start();
		
	}
}
