package Daily_Coding_Practice.Clonning;

public class Deep_Main {
public static void main(String[] args) {
	System.out.println("Hello");
}
}

class Department implements Cloneable{
	String dept ;
	
	Department(String dept){
		this.dept = dept;
	}
	
	public Department clone() {
		try {
			return (Department) super.clone();
		} catch (CloneNotSupportedException e) {
			return null;
		}
	}
}


class Employee implements Cloneable{
	int id;
	String name;
	Department ref;
	
	Employee(int id , String name , Department ref){
		this.id = id;
		this.name = name;
		this.ref = ref;
	}
	
	// Deep cloning
	
	public Employee clone() {
	    try {
			Employee e =  (Employee) super.clone();
			e.ref = this.ref.clone();
			return e;
			
		} catch (CloneNotSupportedException e) {
			return null;
		}
	}
}
