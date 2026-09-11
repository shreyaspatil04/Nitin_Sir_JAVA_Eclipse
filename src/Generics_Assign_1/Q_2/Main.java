package Generics_Assign_1.Q_2;


/*
 * create a generic class which can accept any type
		with setters , getters and toString methods.

   create the object of above generic class and invoke its setters , getters and display the object.
 */
public class Main {
	public static void main(String[] args) {
		Generics_Class<Integer> obj = new Generics_Class();
		
		obj.set_Value(12);
		int n = obj.get_Value();
		System.out.println(obj);
	}
}



class Generics_Class <T>{
	
	private T value;
	
	
	// setter
	public void set_Value(T value) {
		this.value = value;
	}
	
	// getter
	 public T get_Value() {
		 return value;
	 }
	 
	 @Override
	public String toString() {
		
		 return "Data [Value]: "+value;
	}
	
}