package Generics_Assign_1.Q_3;

import java.util.Iterator;
import java.util.LinkedList;

/*
 * 
3) create LinkedList with the values 10,20,30 and 40.
display it.
now insert 500 in the beginning.
	insert 400 at 2nd position.
	add 1000 at the end.
display the list again.
 */
public class Main {

	public static void main(String[] args) {
		LinkedList<Integer> ll = new LinkedList<>();
		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(40);
		
		
		Iterator<Integer> itr = ll.iterator();
		
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		
		ll.addFirst(500);
		ll.addLast(1000);
		
		// 2nd position 
		ll.add(1,400);
		
		
	   System.out.println("After Modification...");	
	   
	    itr = ll.iterator();
     
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		
	}
}
