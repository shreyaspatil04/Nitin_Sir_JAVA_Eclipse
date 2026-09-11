package Generics_Assign_1.Q_5;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
 * 5) create a class MyNum with
		private int num;
		parameterized constructor

	
Demo class with main
	create 4 objects of MyNum by passing different integers.
	store these 4 objects inside "ArrayList"
	and now store that ArrayList inside file system.
	
	read ArrayList from file and traverse it using Iterator.
 */

public class Main {
	public static void main(String[] args) {
		Myclass m1 = new Myclass(11);
		Myclass m2 = new Myclass(12);
		Myclass m3 = new Myclass(13);
		Myclass m4 = new Myclass(14);
		Myclass m5 = new Myclass(15);
		
		
		// store reference in arrayList 
		List<Myclass> list = new ArrayList<>();
		list.add(m1);
		list.add(m2);
		list.add(m3);
		list.add(m4);
		list.add(m5);
		
		
		
		// store in file
		
		try {
		FileOutputStream f1 = new FileOutputStream("src/Generics_Assign_1/Q_5/data.txt");
		ObjectOutputStream out = new ObjectOutputStream(f1);
		
		// Write ArrayList into file
        out.writeObject(list);
		
		out.close();
		f1.close();
		
		}catch (Exception e) {
			System.out.println(e);
		}
		
		
		// read from file
		
		try {
			FileInputStream f2 = new FileInputStream("src/Generics_Assign_1/Q_5/data.txt");
			ObjectInputStream read = new ObjectInputStream(f2);
			
			List<Myclass> list_2 = (List<Myclass>) read.readObject();
			
			
			
			read.close();
			f2.close();
			
			
			// Iterator 
			Iterator<Myclass> itr = list_2.iterator();
			
			while (itr.hasNext()) {
				System.out.println(itr.next());
				
			}
			
			
		}catch (Exception e) {
			System.out.println(e);	
	}
}
}

class Myclass implements Serializable{
	private int n;
	
	public Myclass(int n) {
		this.n = n;
	}
	
	@Override
		public String toString() {
			
			return "Value : "+n;
		}
}
