package Day_2;


/*
 * 
 * 
 * 
 * 1)create a class "Shape" with 2 attributes, "width" and "height". Make sure one can not access these attributes directly.
provide accessor methods on these attributes and allow them to call from outside of your class.

2) Define a class "MyClass" and make sure clients can instantiate it , 
a) without any argument
b) with one int argument
c) with two int arguments

3) Define a class "Emp" with private static member "int cnt".
How will u make sure that outsiders can read the value of cnt ?

4) Define a class "DemoOb". 
create an instance of it. // object
now create a reference and assign the reference created in the above statement.
	Discuss what happens?
Now since u have 2 references, take one of the reference and assign a new instance of the class.
	Discuss what happens?
(For ur discussion, write necessary comments in the program)

5) Define 3 classes A , B and C
in all these classes create static and nonstatic variables as well as methods.
	Now Define a class "Demo" ,in which define "main" function. From this main function try to access all the members of A ,B  and C.

6) define static initializers in the above A,B and C classes and check the order of their execution.






// Q.1 create a class "Shape" with 2 attributes, "width" and "height". Make sure one can not access these attributes directly.
provide accessor methods on these attributes and allow them to call from outside of your class.

 */
/*
public class Main {
   public static void main(String[] args) {
	Shape s1 = new Shape();
	s1.setHeight(67.4340);
	s1.setWidth(45.5656);
	System.out.println(s1.getHeight());
	System.out.println(s1.getWidth());
 }
   
}
   
   
   class Shape{
	   private  double height ;
	   private double width ;
	   
	   
	   public double getHeight() {
		   return height;
	   }
	   public void setHeight(double height) {
		   this.height = height;
	   }
	   public double getWidth() {
		   return width;
	   }
	   public void setWidth(double width) {
		   this.width = width;
	   }
	      
   }
   */





/*
//2) Define a class "MyClass" and make sure clients can instantiate it , 
a) without any argument
b) with one int argument
c) with two int arguments
*/

/*
public class Main {
	public static void main(String[] args) {
		MyClass m1 = new MyClass();
		MyClass m2 = new MyClass(12);
		MyClass m3 = new MyClass(13,56);
	}
}

class MyClass{
	
	 MyClass(){
		 System.out.println("Hello from default constructor");
	 }
	 
	 MyClass(int n){
		 System.out.println("Hello from parameterized constructor (one Integer)");
	 }
	 
	 MyClass(int n1 ,int n2){
		 System.out.println("Hello from parameterized constructor (Two Integer)");
	 }
	 }
*/



/*
 * 3) Define a class "Emp" with private static member "int cnt".
   How will u make sure that outsiders can read the value of cnt ?

 */

/*
public class Main {
	public static void main(String[] args) {
		System.out.println();
		Emp e1 = new Emp();
		System.out.println(e1.get_Cnt());
	}
}

class Emp {
	private static int cnt = 45;
	
	public int get_Cnt () {
		return cnt;
	}
}
*/




/*

// 4) Define a class "DemoOb". 
create an instance of it.
now create a reference and assign the reference created in the above statement.
	Discuss what happens?
Now since u have 2 references, take one of the reference and assign a new instance of the class.
	Discuss what happens?
(For ur discussion, write necessary comments in the program)

*/

/*
public class Main {
	
	public static void main(String[] args) {
		Demo0b d1 =  new Demo0b(); // created 1st instance (object)
		Demo0b d2 = d1;  // created another instance (object) referring same object d1 is referring to
		
		// check reference 
	    System.out.println(d1 == d2);
		
		d2 = new Demo0b();  // now d2 will refer to new object
	    System.out.println(d1 == d2);
	}
}

class Demo0b {
	
}

*/













/*

//5) Define 3 classes A , B and C
in all these classes create static and nonstatic variables as well as methods.
Now Define a class "Demo" ,in which define "main" function. From this main function 
try to access all the members of A ,B  and C.

*/
/*
public class Main {
	public static void main(String[] args) {
		A obj_of_a = new A();
		B obj_of_b = new B();
		C obj_of_c = new C();
		
		// Accessing Class A member
		System.out.println(obj_of_a.get_Number());
		System.out.println(obj_of_a.get_static_num());
		
		// Accessing Class A member
		System.out.println(obj_of_b.get_Number());
		System.out.println(obj_of_b.get_staticNumber());
		
		// Accessing Class A member
		System.out.println(obj_of_c.get_Number());
		System.out.println(obj_of_c.get_staticNumber());
	}
}

class A{
	static int a = 1;
	int a1 = 2;
	
	public int get_Number() {
		return a1;
	}
	
	public static int  get_static_num() {
		return a;
	}
}

class B{
	static int b = 3;
	int b1 = 4;
	
	public int get_Number() {
		return b1;
	}
	
	public static int get_staticNumber() {
		return b;
	}
	
}

class C{
	static int c = 5;
	int c1= 6;
	
	public int get_Number() {
		return c1;
	}
	
	public static int get_staticNumber() {
		return c;
	}
}

*/









/*
// 6) define static initializers in the above A,B and C classes and check the order of their execution.

public class Main {
	
	public static void main(String[] args) {
		System.out.println("Inside main function...");
		A obj_a = new A();
		B obj_b = new B();
		C obj_c = new C();
	}
	
}

class A{
	static {
		System.out.println("Inside A static block...");
	}
	
}


class B{
static {
	System.out.println("Inside B static block...");
	}
	
}


class C{
static {
	System.out.println("Inside C static block...");
	}
	
}


*/








// Assignment - 1
/*
Assignment 1 – Student Record System
Create a Student class with:
•	id
•	name
•	marks
Requirements:
•	Create parameterized constructor
•	Create static variable collegeName (same for all students)
•	Create static method to change college name
•	Create a method to display student details
•	Create 5 objects and print details
*/


/*

public class Main {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.setName("Ramesh");
		s1.setId(101);
		s1.setMarks(82);
		Student s2 = new Student(102, "Amit", 91);
		Student s3 = new Student(103, "Sunil", 92);
		Student s4 = new Student(104, "Pratik", 93);
		Student s5 = new Student(105, "Krishna", 94);
		
		s1.display_Details();
		System.out.println();
		
		s2.display_Details();
		System.out.println();
		
		
		s3.display_Details();
		System.out.println();
		
		s4.display_Details();
		System.out.println();
		
		s5.display_Details();
		System.out.println();
		
	}
}

class Student {
	static String college_name = "SM_Vita";
	private int id;
	private String name;
	private int marks;
	
	Student(){
		System.out.println("please Enter your details..");
	}
	
	Student(int id , String name , int marks){
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	
	public static void Change_college_name(String college_name) {
		Student.college_name = college_name;
	}
	
	public void display_Details() {
		System.out.println("Id :- "+id);
		System.out.println("Name :- "+name);
		System.out.println("Marks :- "+marks);
		System.out.println("College Name :- "+college_name);
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}
}

*/







/*
 * Assignment 2 – Bank Account System
Create a BankAccount class with:
•	accountNumber
•	accountHolderName
•	balance
Requirements:
•	Constructor to initialize all fields
•	Static variable bankName
•	Static method to display bank name
•	Instance methods: deposit(), withdraw()
•	Create 3 accounts and test operations

 */

/*
public class Main{
	public static void main(String[] args) {
		BankAccount user_1 = new BankAccount(101,"Shreyas",9000);
		BankAccount user_2 = new BankAccount(102,"Dipesh",9000);
		BankAccount user_3 = new BankAccount(103,"Aishwarya",9000);
		
		
		user_1.deposit(100);
		user_2.deposit(200);
		
		user_3.withdraw(10000);
		user_1.withdraw(1000);
		
		user_1.Display_Details();
		System.out.println();
		
		user_2.Display_Details();
		System.out.println();
		
		user_3.Display_Details();
		System.out.println();
	}
}

class BankAccount{
	
	private static String  bank_name = "Vita Bank";
	private int accountNumber;
	private String accountHolderName;
	private int balance;
	
	
	BankAccount(){
		System.out.println("Enter details...");
	}


	public BankAccount(int accountNumber, String accountHolderName, int balance) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		
	}
	
	public void Display_Details() {
		System.out.println("Account Id :- "+accountNumber);
		System.out.println("Account Holder Name :- "+accountHolderName);
		System.out.println("Bank Name : - "+BankAccount.bank_name);
		System.out.println("Account balance :- "+balance);
		
		
	}

    public void deposit(int n) {
    	if(n>0) {
    	this.balance += n;
    	}
    }
    
    public void withdraw(int n) {
    	if(this.balance > 0 && n<= this.balance) {
    		this.balance -= n;
    	}else {
    		System.out.println("Insufficient balance");
    	}
    }
}
*/







/*
 * Assignment 3 – Employee Management
Create an Employee class with:
•	id
•	name
•	salary
Requirements:
•	Constructor to initialize values
•	Static variable companyName
•	Static variable employeeCount (increment in constructor)
•	Static method to display total employees
•	Method to display employee details


 */

/*
public class Main{
	public static void main(String[] args) {
		Employee e1 = new Employee(101,"Abhijit",150000);
		Employee e2 = new Employee(102,"Abhi",10000);
		Employee e3 = new Employee(103,"Abhishek",50000);
		
		int count = Employee.get_Counter();
		System.out.println("Toatl number of employees are : "+count);
		
		e1.Display_Details();
		e2.Display_Details();
		e3.Display_Details();
		
	}
}

class Employee {
	private static int counter = 0;
	private static String Company_name = "JP Morgan";
	private int id;
	private String name;
	private double salary;
	
	
	Employee(){
		System.out.println("Enter details...");
	}


	public Employee(int id, String name, double salary) {
		super();
		counter++;
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public void Display_Details() {
		System.out.println("Employee Id :- "+this.id);
		System.out.println("Employee Name :- "+this.name);
		System.out.println("Employee Salary : - "+this.salary);
		System.out.println("Company Name :- "+Employee.Company_name);
	}
	
	public static int get_Counter() {
		return counter;
	}
	
	
}
*/













/*
 * Assignment 4 – Product Inventory
Create a Product class with:
•	productId
•	productName
•	price
•	quantity
Requirements:
•	Constructor
•	Static variable storeName
•	Method to calculate total value (price × quantity)
•	Static method to change store name
•	Create multiple products and display results

 */
/*
public class Main {
	public static void main(String[] args) {
		// Create multiple products

        // Create multiple products
        Product p1 = new Product(101, "Pen", 10.5f, 5);
        Product p2 = new Product(102, "Book", 50.0f, 2);
        Product p3 = new Product(103, "Bag", 800.0f, 3);

       

        // Display product details
        p1.display();
        System.out.println();

        p2.display();
        System.out.println();

        p3.display();
        System.out.println();

        // Change store name
        Product.Change_name("Shreyas Store");

        p3.display();
        System.out.println();
	}
}

class Product {
	private static String Store_name = "Patel Store";
	private int product_ID;
	private String product_Name;
	private float price;
	private float quantity;
	
	
	public Product(int product_ID, String product_Name, float price, float quantity) {
		super();
		this.product_ID = product_ID;
		this.product_Name = product_Name;
		this.price = price;
		this.quantity = quantity;
	}
	
	public float Total_Amount() {
		return (this.price) * (this.quantity);
	}
	
	public static void Change_name (String s) {
		Product.Store_name = s;
	}
	
	public void display() {
		System.out.println("Product ID : " + product_ID);
        System.out.println("Product Name : " + product_Name);
        System.out.println("Store Name : "+Store_name);
        System.out.println("Price : " + price);
        System.out.println("Quantity : " + quantity);
        System.out.println("Total Value : " + Total_Amount());
	}
}
*/















/*
 * Assignment 5 – Car Showroom
Create a Car class with:
•	brand
•	model
•	price
Requirements:
•	Constructor
•	Static variable showroomName
•	Static method to change showroom name
•	Instance method to display car details
•	Create at least 4 cars

 */
/*
public class Main{
	public static void main(String[] args) {
		
		
		//
		Car c1 = new Car("Toyota", "Fortuner", 3500000);
        Car c2 = new Car("Honda", "City", 1500000);
        Car c3 = new Car("BMW", "X5", 8500000);
        Car c4 = new Car("Audi", "A4", 5500000);
        
        c1.Display();
        c2.Display();
        
        Car.Change_name("BMW showroom");
        
        c3.Display();
        c4.Display();
	}
}

class Car{
	private static String showroomName = "MY_Showroom";
	private String brand ;
	private String model;
	private float price;
	
	
	public Car(String brand, String model, float price) {
		super();
		this.brand = brand;
		this.model = model;
		this.price = price;
	}
	
	public void Display() {
		System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println("Showroom : "+ showroomName);
	}
	
	public static void Change_name(String s) {
		Car.showroomName = s;
	}
	
	
}
*/



/*
 * Assignment 6 – Library Book System
Create a Book class with:
•	bookId
•	title
•	author
•	price
Requirements:
•	Constructor
•	Static variable libraryName
•	Static variable bookCount
•	Increment bookCount inside constructor
•	Display total number of books created

 */


/*
public class Main{
	public static void main(String[] args) {
		Book b1 = new Book(101, "Java", "James", 500);
        Book b2 = new Book(102, "Python", "Guido", 600);
        Book b3 = new Book(103, "C++", "Bjarne", 700);

        b1.Display();
        System.out.println();
        
        b2.Display();
        System.out.println();
        
        b3.Display();

        System.out.println("Total Books Created: " + Book.getCount());
    }
	}


class  Book {
	private static String libraryName="ABC Library";
	private static int bookCount= 0;
	
	private int bookId;
	private  String title;
	private String author;
	private float price;
	
	
	public Book(int bookId, String title, String author, float price) {
		super();
		bookCount++;
		this.bookId = bookId;
		this.title = title;
		this.author = author;
		this.price = price;
	}


	public Book() {
		super();
		bookCount++;
		System.out.println("Please enter details...");
		
	}
	
	
	public static int getCount() {
		return bookCount;
	}
	
	
	public void Display() {
		System.out.println("Bookid : "+bookId);
		System.out.println("Title : "+title);
		System.out.println("Author : "+author);
		System.out.println("Price : "+price);
		System.out.println("Library Name : "+libraryName);
		System.out.println("Book_Count "+ bookCount);
	}
}
*/








/*
 * Assignment 7 – Hospital Patient System
Create a Patient class with:
•	patientId
•	name
•	disease
•	age
Requirements:
•	Constructor
•	Static variable hospitalName
•	Static method to update hospital name
•	Method to display patient details
•	Create 5 patient objects

 */

/*
public class Main{
	
	public static void main(String[] args) {
		    Patient p1 = new Patient(101, "Rahul", "Fever", 25);
	        Patient p2 = new Patient(102, "Amit", "Cold", 30);
	        Patient p3 = new Patient(103, "Priya", "Diabetes", 35);

	        p1.display();
	        p2.display();
	        p3.display();

	       
	        Patient.change_Name("Lilavati  Hospital");

	        p1.display();

	}
}

class Patient {
	
	private static String  hospital_Name ="Vita Hospital";
	private int patient_Id;
	private String name ;
	private String disease;
	private int age;
	
	
	public Patient(int patient_Id, String name, String disease, int age) {
		super();
		this.patient_Id = patient_Id;
		this.name = name;
		this.disease = disease;
		this.age = age;
	}
	
	public static void change_Name(String s) {
		Patient.hospital_Name = s;
	}
	
	public void display() {
		System.out.println("Patient ID   : " + patient_Id);
        System.out.println("Name         : " + name);
        System.out.println("Disease      : " + disease);
        System.out.println("Age          : " + age);
        System.out.println("Hospital     : " + hospital_Name);
	}
}

*/





/*
 * Assignment 8 – Mobile Phone Store
Create a MobilePhone class with:
•	brand
•	model
•	price
Requirements:
•	Constructor
•	Static variable storeLocation
•	Static method to change store location
•	Method to apply discount (reduce price by 10%)
•	Display updated price


 */

/*
public class Main{
	public static void main(String[] args) {
		 MobilePhone m1 = new MobilePhone("Samsung", "S24", 50000);
	        MobilePhone m2 = new MobilePhone("Apple", "iPhone 15", 70000);

	        System.out.println("Before Discount:");
	        m1.display();
	        m2.display();

	       
	        m1.apply_discount();
	        m2.apply_discount();

	        System.out.println(" After Discount:");
	        m1.display();
	        m2.display();

	        
	        MobilePhone.change_location("Mumbai");

	        System.out.println(" After changing store location:");
	        m1.display();
	        m2.display();
	}
}

class MobilePhone{
	private static String storeLocation ;
	private String brand ;
	private String model;
	private float price;
	
	
	public MobilePhone(String barnd, String model, float price) {
		super();
		this.brand = barnd;
		this.model = model;
		this.price = price;
	}
	
	static void change_location(String s) {
		storeLocation = s;
	}
	
	public void apply_discount() {
		price -= (price *(10.0/100));
	}
	
	 public void display() {
	        System.out.println("Brand          : " + brand);
	        System.out.println("Model          : " + model);
	        System.out.println("Price          : " + price);
	        System.out.println("Store Location : " + storeLocation);
	        
	    }
	
	
}
*/




/*
 *Assignment 9 – University Course System
Create a Course class with:
•	courseId
•	courseName
•	duration
Requirements:
•	Constructor
•	Static variable universityName
•	Static method to change university name
•	Method to display course details
•	Create multiple course objects
 
 */

/*
public class Main {
    public static void main(String[] args) {

       
        Course c1 = new Course(101, "Java", 6);
        Course c2 = new Course(102, "Python", 4);
        Course c3 = new Course(103, "Web Development", 8);

        c1.display();
        System.out.println();
        
        c2.display();
        System.out.println();
        
        c3.display();
        System.out.println();

        Course.change_university_name("Mumbai University");

        c1.display();
        System.out.println();
        
        c2.display();
        System.out.println();
        
        c3.display();
        
    }
}

class Course {

    private static String universityName = "ABC University";

    private int courseId;
    private String courseName;
    private int duration;

    public Course(int courseId, String courseName, int duration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.duration = duration;
    }

    public static void change_university_name(String name) {
        universityName = name;
    }

    public void display() {
        System.out.println("Course ID       : " + courseId);
        System.out.println("Course Name     : " + courseName);
        System.out.println("Duration        : " + duration + " months");
        System.out.println("University Name : " + universityName);
        
    }
}



/*
 * Assignment 10 – Electricity Bill System
Create an ElectricityBill class with:
•	consumerId
•	consumerName
•	unitsConsumed
Requirements:
•	Constructor
•	Static variable costPerUnit
•	Static method to change cost per unit
•	Method to calculate total bill
•	Create multiple consumers and calculate bills

 */

/*
public class Main{
	public static void main(String[] args) {
	
        // Create multiple consumers
        ElectricityBill e1 = new ElectricityBill(101, "Rahul", 100);
        ElectricityBill e2 = new ElectricityBill(102, "Amit", 200);
        ElectricityBill e3 = new ElectricityBill(103, "Priya", 150);
        
        

        System.out.println("Rahul Bill : " + e1.total_bill());
        System.out.println("Amit Bill  : " + e2.total_bill());
        System.out.println("Priya Bill : " + e3.total_bill());
        
        ElectricityBill.change_cost_per_unit(4.0f);
        
        System.out.println();
        
        System.out.println("Rahul Bill : " + e1.total_bill());
        System.out.println("Amit Bill  : " + e2.total_bill());
        System.out.println("Priya Bill : " + e3.total_bill());
    }

	}


class ElectricityBill{
	static float costPerUnit = 2.0f;
	
	private int consumerID;
	private String consumerName;
	private float unitsConsumed;
	
	
	
	public ElectricityBill(int consumerID, String consumerName, float unitsConsumed) {
		super();
		this.consumerID = consumerID;
		this.consumerName = consumerName;
		this.unitsConsumed = unitsConsumed;
	}
	
	public static void change_cost_per_unit (float f) {
		costPerUnit = f;
	}
	
	public float total_bill () {
		return unitsConsumed*(costPerUnit);
	}
	
	
	
}
*/














