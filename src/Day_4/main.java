package Day_4;


// inheritance Assignment.....


/*
public class main {

	
	//1)	Define 2 classes “First” and “Second” with member variables 
	//, member functions and constructors of  your choice. Now define a class 
	//“Two” in which define main function . In main function create various instances
	//of First and Second  and call their individual member functions.
	public static void main(String[] args) {
		
		first f1 = new first(40);
		second s1 = new second(45);
		f1.display();
		s1.display();

	}
	

}

class first{
	private int num;
	
	first(int num){
		this.num = num;
	}
	
	void display() {
		System.out.println(num);
	}
}


class second{
	private int num;
	
	second(int num){
		this.num = num;
	}
	
	void display() {
		System.out.println(num);
	}
}
*/






/*
 * 2)	Create a class with static and non-static
 *  member variables. Define static and non-static member functions.
 *   Create instance of this class and call both static and non-static member functions.
 *   
 *   */


/*
public class main{
	
	
	public static void main(String[] args) {
		A a = new A();
		B b = new B();
		
		a.display();
		b.display();
		
		A.display_static();
		B.display_static();
		
	}
}


class A{
	static int a = 10;
	int b = 45;
	
	
	void display() {
		System.out.println(b);
	}
	static void display_static() {
		System.out.println(a);
	}
}

class B{
	static int a2 = 10;
	int b2 = 45;
	
	
	void display() {
		System.out.println(b2);
	}
	static void display_static() {
		System.out.println(a2);
	}
}
*/



/*
 *3)	Define a class “Check” in which declare 
 *member variables using  different accessibility modifiers
 * i.e.  <default>, private ,public and protected.   
 * Define a function “disp”  which should be public. 
 *  Define a class “CheckDemo” in which you will write “main()” function. 
 *  Create an instance of  the class “Check” and  show how many  variables 
 *  can be accessed directly and how many indirectly
 */


/*
public class main{
	public static void main(String[] args) {
		Check c = new Check();
		System.out.println(c.a);
		System.out.println(c.b);
		System.out.println(c.c);
		c.display();
	}
}

class Check{
	
	int a = 10;
	public int b =  20;
	protected int  c = 30;
	private int d = 40;
	
	
	public void display() {
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
	}
	
	
}

*/


/*
 * 4)	Show the example of single level inheritance with constructor invocation.
 */


/*
public class main{
	public static void main(String[] args) {
		B b1 = new B();
	}
}

class A{
	A(){
		System.out.println("Inside A constructor...");
	}
}


class B extends A{
	B(){
		System.out.println("Inside B constructor..");
	}
}

*/




//5)	Show the example of multi-level inheritance with constructor invocation.

/*
public class main{
	public static void main(String[] args) {
		C obj = new C();
		
	}
}

class A{
	A(){
		System.out.println("Inside A constructor");
	}
}


class B extends A{
	B(){
		super();
		System.out.println("Inside B constructor");
	}
	
}

class C extends B{
	C(){
		super();
		System.out.println("Inside C constructor..");
	}
}
*/




//6)	Show the example of hierarchical inheritance with constructor invocation.

/*
public class main{
	public static void main(String[] args) {
		D d = new D();
		C c = new C();
		B b = new B();
		
	}
}


class A{
	A(){
		System.out.println("Inside A constructor");
	}
}

class B extends A{
	B(){
		System.out.println("inside B constructor");
	}
}

class C extends A{
	C(){
		System.out.println("Inside C constructor");
	}
}

class D  extends A{
	D(){
		System.out.println("Inside D constructor");
	}
}

*/


//7)	Define a parent and a child class . Now explain function overriding with Example.

/*
public class main{
	public static void main(String[] args) {
		C obj = new C();
		obj.displ();
	}
}

class A{
	void displ() {
		System.out.println("A class method is called");
	}
}

class B extends A{
	
void displ() {
		System.out.println("B class method is called");
	}
}

class C extends B{
void displ() {
		System.out.println("C class method is called");
	}
}
*/






/*
 * 
 * 8)	  Define a parent class with one function. Define child class with the function having
 *  same name as of parent class function, but having different argument.
Create an instance of child class and call the functions. Make sure u have followed
 the concept of “function overloading “ in inheritance.

 * */
/*
public class main{
	public static void main(String[] args) {
		B obj = new B();
		obj.take_values_from_user(12,34);
		obj.take_values_from_user("Hello everyone...");
	}
}

class A {
	void take_values_from_user(int n1, int n2) {
		System.out.println("Values are "+n1+" and "+n2);
	}
}

class B extends A{
	void take_values_from_user(String s) {
		System.out.println(s);
	}
}

*/





/*
 * 9)	Define a class “Shape” with “draw()” function . Now derive  classes like “Circle”
 * , “Polygon”,”Rectangle” etc. from “Shape” and override “draw()” function. Define a class 
 * “ShapeDemo” in which  write  main()  function. In the main function create a reference to 
 * Shape class referring to any of the sub class. Using this reference, call “draw()” and check the result.
 * 
 */

/*
public class main{
	public static void main(String[] args) {
		Shape s = new Circle();
		s.draw();
		
		Shape s1 = new Rectangle();
		s1.draw();
		
		Shape s2 = new Polygon();
		s2.draw();
		
	}
}

class Shape{
	void draw() {
		
	}
}

class Circle extends Shape{
void draw() {
	System.out.println("Drawing a circle...");
	}
}

class Polygon extends Shape{
void draw() {
	System.out.println("Drawing a polygon...");
	}
}

class Rectangle extends Shape{
void draw() {
	System.out.println("Drawing a rectangle...");
	}
}

*/




/*

Access Specifiers Q. 10 ....




packA
	public class Base
		private fun1
		fun2
		protected fun3
		public fun4


	public class Sub1 extends Base
		public void disp1()
		{
			fun1() // no
			fun2() // yes
			fun3() // yes
			fun4() // yes
		}

packB
	public class Sub2 extends Base
	{
		public void disp2()
		{
			fun1() // no
			fun2() // no
			fun3() // yes
			fun4() // yes
		}
	}

	public class OtherClass
	{
		public void disp3()
		{
			fun1()/fun2()/fun3() // no
			Base b=new Base();
			b.fun4();
		}
	}


public class Demo [ outside any package ]
	main
		create objects of Sub1,Sub2 and OtherClass and invoke disp1,disp2 and disp3






package packA;

public class Base {

    private void fun1() {
        System.out.println("Base fun1");
    }

    void fun2() {
        System.out.println("Base fun2");
    }

    protected void fun3() {
        System.out.println("Base fun3");
    }

    public void fun4() {
        System.out.println("Base fun4");
    }
}




package packA;

public class Sub1 extends Base {

    public void disp1() {
        fun2();
        fun3();
        fun4();
    }
}



package packB;

import packA.Base;

public class Sub2 extends Base {

    public void disp2() {
        fun3();
        fun4();
    }
}



package packB;

import pack1.Base;

public class OtherClass {

    public void disp3() {
        Base b = new Base();
        b.fun4();
    }
}






import packA.Sub1;
import packB.Sub2;
import packB.OtherClass;

public class Demo {

    public static void main(String[] args) {

        Sub1 s1 = new Sub1();
        Sub2 s2 = new Sub2();
        OtherClass o = new OtherClass();

        s1.disp1();
        s2.disp2();
        o.disp3();
    }
}

*/