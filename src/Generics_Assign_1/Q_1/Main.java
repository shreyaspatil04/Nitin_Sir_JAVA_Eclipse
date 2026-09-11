package Generics_Assign_1.Q_1;

import java.util.*;

/*
 * 1) accept 10 numbers from user and add them inside the ArrayList.
using ListIterator display all the numbers.
 */
public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Integer> list = new ArrayList<>();
		System.out.println("Enter 10 numbers :");
		
		for(int i=1 ; i<=10 ; i++) {
			int n = sc.nextInt();
			list.add(n);
		}
		
		Iterator<Integer> i = list.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
	}
}
