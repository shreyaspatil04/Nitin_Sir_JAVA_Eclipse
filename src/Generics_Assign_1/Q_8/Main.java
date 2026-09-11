package Generics_Assign_1.Q_8;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
 * 8) create a class "MyClass".
create 5 different objects of it.
add them in a ArrayList.
store ArrayList in file.
Now open a file, read ArrayList and display all objects.

 */
public class Main {
	public static void main(String[] args) {
		MyClass m1 = new  MyClass(101, 999999);
		MyClass m2 = new  MyClass(101, 888888);
		MyClass m3 = new  MyClass(101, 777777);
		MyClass m4 = new  MyClass(101, 666666);
		
		List<MyClass> list = new ArrayList<MyClass>();
		
		list.add(m1);
		list.add(m2);
		list.add(m3);
		list.add(m4);
		
		
		// add to file
		try {
			FileOutputStream f1 = new FileOutputStream("src/Generics_Assign_1/Q_8/data.txt");
			ObjectOutputStream ob1 = new ObjectOutputStream(f1);
			
			ob1.writeObject(list);
			
			ob1.close();
			f1.close();
			
		}catch (Exception e) {
			System.out.println(e);
		}
		
		
		// read from file
		
		try {
			FileInputStream f2 = new FileInputStream("src/Generics_Assign_1/Q_8/data.txt");
			ObjectInputStream ob2 = new ObjectInputStream(f2);
			
			List<MyClass> list_2 = (List<MyClass>) ob2.readObject();
			
			ob2.close();
			f2.close();
			
			Iterator<MyClass> itr = list_2.iterator();
			
			while (itr.hasNext()) {
				System.out.println(itr.next());	
			}
			
			
		}catch (Exception e) {
			System.out.println(e);
		}
	
	}
}

class MyClass implements Serializable {
	private int id;
	private int password;
	
	
	public MyClass(int id, int password) {
		super();
		this.id = id;
		this.password = password;
	}
	
	@Override
		public String toString() {
			// TODO Auto-generated method stub
			return "Id : "+id+
					" Password : "+password;
		}
	
}
