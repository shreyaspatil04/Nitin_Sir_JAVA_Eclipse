package Daily_Coding_Practice.Clonning;


class Dept_Shallow {

	String name;
	
	Dept_Shallow(String name){
		this.name = name;
	}
}

class employee implements Cloneable{
	int id;
	String name;
	Dept_Shallow dept_name;
	
	employee(int id , String name , Dept_Shallow ref){
		this.id = id;
		this.name = name;
		this.dept_name = ref;
	}
	
	
	// shallow cloning 
	public employee clone() {
		try {
			return (employee) super.clone();
		}catch (CloneNotSupportedException e) {
			return null;
		}
	}
}





public class Main {
	public static void main(String[] args) {
		Dept_Shallow d1 = new Dept_Shallow("IT");
		
		employee e1 = new employee(12,"Rahul",d1);
		
		employee e2 = e1.clone();
		
		 System.out.println("Original Employee : " + e1.name);
	     System.out.println("Cloned Employee   : " + e2.name);
	     
	     System.out.println("\n");
	     
	     System.out.println("\nOriginal Department : " + e1.dept_name.name);
	     System.out.println("Cloned Department   : " + e2.dept_name.name);
	     
	     
	      e2.dept_name.name = "HR";

	        System.out.println("\nAfter changing cloned employee's department:");

	        System.out.println("Original Department : " + e1.dept_name.name);
	        System.out.println("Cloned Department   : " + e2.dept_name.name);
	}
}

