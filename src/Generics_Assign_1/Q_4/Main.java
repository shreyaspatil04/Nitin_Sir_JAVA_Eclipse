package Generics_Assign_1.Q_4;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
/*
 * add 5 numbers inside CopyOnWriteArrayList and show how can you 
 * add one more number at the same time of traversal through its iterator.

 */
public class Main {
    public static void main(String[] args) {
		
    	List<Integer> l1 = new CopyOnWriteArrayList<Integer>();
    	
    	l1.add(11);
    	l1.add(12);
    	l1.add(13);
    	l1.add(14);
    	l1.add(15);
    	
    	boolean added = false;
    	Iterator<Integer> itr = l1.iterator();
    	
    	while (itr.hasNext()) {
			System.out.println(itr.next());
			if(added != true) {
			l1.add(16);
			added = true;
			}
		}
    	
    
    	
    	itr = l1.iterator();
    	
    	while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
