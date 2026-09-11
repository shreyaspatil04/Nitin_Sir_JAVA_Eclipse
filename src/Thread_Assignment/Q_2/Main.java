package Thread_Assignment.Q_2;

/*
 * 2) above program  using "implements Runnable" method.
 */
public class Main implements Runnable{
	
	public void run(){
		 for(char i= 'A'; i<'J'; i++) {
			 System.out.println(i);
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
