package Generics_Assign_1.Q_7;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
 * 7) 
Create an interface Product with a method displayDetails().

Create two classes:

Electronics and Groceries 

Both should implement Product.

Store objects of both the classes in a ArrayList<Product>.

store ArrayList in the file , then read ArrayList from the file and display.


 */
public class Main {
	public static void main(String[] args) {
		Electronics e1 = new Electronics(101, 999990);
		Electronics e2 = new Electronics(102, 999990);
		
		Groceires g1 = new Groceires(111, 999);
		Groceires g2 = new Groceires(112, 999);
		
		
		List<Product> list = new ArrayList<Product>();
		list.add(e1);
		list.add(e2);
		list.add(g1);
		list.add(g2);
		
		
		// // add to text file
		try {
			FileOutputStream f1 = new FileOutputStream("src/Generics_Assign_1/Q_7/data.txt");
			ObjectOutputStream o1 = new  ObjectOutputStream(f1);
			
			o1.writeObject(list);
			
			o1.close();
			f1.close();
			
		}catch (Exception e) {
			System.out.println(e);
		}
		
		
		
		// read data 
		
		try {
			FileInputStream f2 = new FileInputStream("src/Generics_Assign_1/Q_7/data.txt");
			ObjectInputStream ob2 = new ObjectInputStream(f2);
			
			List<Product> list_2 = (List<Product> )ob2.readObject();
			
			ob2.close();
			f2.close();
			
			Iterator<Product> itr = list_2.iterator();
			
			while (itr.hasNext()) {
				System.out.println(itr.next());
				
			}
			
			
		}catch (Exception e) {
			System.out.println(e);
		}
	}
}

interface Product extends Serializable{
	
}

class Electronics implements Product{
	private int prod_id;
	private int price;
	
	public Electronics(int prod_id, int price) {
		super();
		this.prod_id = prod_id;
		this.price = price;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "product_id : "+prod_id+
				" price : " + price;
	}
	
}
class Groceires implements Product{
	private int prod_id;
	private int price;
	
	public Groceires(int prod_id, int price) {
		super();
		this.prod_id = prod_id;
		this.price = price;
	}
	
	@Override
		public String toString() {
			// TODO Auto-generated method stub
			return "product_id : "+prod_id+
					" price : " + price;
		}
}
