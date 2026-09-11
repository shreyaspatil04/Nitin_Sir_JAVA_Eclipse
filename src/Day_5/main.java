package Day_5;


/*
class A{
	A(int n){
		System.out.println("Inside A constructor..");
	}
}

class B extends A{
	B(){
		super(12);
		System.out.println("inside B constructor..");
	}
}

class C extends B{
	C(){
		System.out.println("inside c constructor..");
	}
}


public class main {

	
	 * 1) Create a multi-level inheritance , instantiate the child class and observe constructor
	 *  invocation.Also show, if needed how will u invoke parent class constructor from child class ?

	 
	public static void main(String[] args) {
		C obj = new C();
		
		
	}

}
*/


/*
 * 
 * 2) create a class "Vehicle", define a method "public void start()" in it.
 *  From this class derive a class FourWheeler. How will u override "start()" method of parent class ?

 */

/*
class Vehicle{
	public void start() {
		System.out.println("Start vehicle....");
	}
}

class FourWheeler {
	public void start() {
		System.out.println("Start fourwheeler...");
	}
}

public class main{
	public static void main(String[] args) {
		FourWheeler f = new FourWheeler();
		f.start();
	}
}

*/




/*
 * 
 * 3) Go for Hierarchical inheritance, create instances 
 * of child class and observe constructor invocation.

 * */

/*
class A{
	A(){
	System.out.println("A ");	
	}
}

class B extends  A{
	B(){
		System.out.println("B");	
	}
}

class C extends A{
	C(){
		System.out.println("C");	
	}
}

public class main{
	public static void main(String[] args) {
		C obj = new C();
		System.out.println("|||||||||||||||||||||||||||||");
		B obj1 = new B();
		
	}
}


*/


/*
 * 4) Create a class "Top1" with "disp1()" method.
From this class Derive "Bottom1", "Bottom2" and "Bottom3" classes ,override the "disp1()".
Now show how will u achieve dynamic polymorphism.

 */

/*
class Top1{
	void displ() {
		System.out.println("Top1");
	}
}

class Bottom1 extends Top1{
  void displ() {
	  System.out.println("Bottom1");
	}
}

class Bottom2  extends Top1{
void displ() {
	System.out.println("Bottom2");
	}
}

class Bottom3  extends Top1{
void displ() {
	System.out.println("Bottom3");
	}
}


public class main{

	static void show(Top1 ref) {
		ref.displ();
	}
	public static void main(String[] args) {
	    
		show(new Bottom2());
		show(new Bottom1());
		show(new Bottom3());
		
	}
}

*/

// by using base array.... 

/*
class Top1{
	void displ() {
		System.out.println("Top1");
	}
}

class Bottom1 extends Top1{
  void displ() {
	  System.out.println("Bottom1");
	}
}

class Bottom2  extends Top1{
void displ() {
	System.out.println("Bottom2");
	}
}

class Bottom3  extends Top1{
void displ() {
	System.out.println("Bottom3");
	}
}


public class main{


	public static void main(String[] args) {
	    Top1 arr[] = new Top1[3];
	    
	    arr[0]=new Bottom1();
	    arr[1]=new Bottom2();
	    arr[2]=new Bottom3();
	    
		for(int i=0 ; i<3 ; i++) {
			arr[i].displ();
		}
	}
}






/*
 * 5) create abstract class Shape. declare "draw()" function as abstract.
 *  From this class define "Triangle","Polygon" and "Circle" .
create an array of Shape having 3 elements.
store child objects into this array . and call
their draw function.

 */

/*
abstract class shape {
	abstract void shape();
}

class Traingle extends shape{
	void shape() {
		System.out.println("Triangle ");
	}
	
}

class Polygon extends shape{
void shape() {
	System.out.println("Polygon");
	}
}

class Circle extends shape{
void shape() {
	System.out.println("Circle");
	}
}

public class main{
	public static void main(String[] args) {
		Circle c = new Circle();
		c.shape();
	}
}

*/








/*
 * 6) Define interface "A" with "disp1()" method.
Derive from "A", interface "B" with "disp2" method.
Derive class "C" , from "B".
Instantiate class "C" and call its members as well as derived from parent interfaces.

 */

/*
public class main{
	public static void main(String[] args) {
		C obj = new C();
		obj.disp1();
		obj.disp2();
	}
}


package Day_5;

public interface A {
	void disp1();
}


package Day_5;

public interface B extends A {
	void disp2();
}



package Day_5;

public class C implements B {

	

	@Override
	public void disp1() {
	System.out.println("displ1");
		
	}

	@Override
	public void disp2() {
		System.out.println("displ2");
		
	}

}


*/




/*
 * 
 * 7) Define class "Parent1" with some data.
Define interface "Parent2" with some methods.
Derive a class "Child" from "Parent1" and "Parent2", instantiate it and call the members.
 */

/*

class Parent1 {
	void love() {
		System.out.println("parent1 love...");
	}
	
	void care() {
		System.out.println("Parent1 care...");
	}
}


class Child extends Parent1 implements Parent2{

	@Override
	public void support() {
	 System.out.println("support from child");
		
	}

	@Override
	public void job() {
		System.out.println("job of children");
		
	}
	
	void love() {
		System.out.println("love from children..");
	}
	
}

public class main{
	public static void main(String[] args) {
		Child c = new Child();
		c.love();
		c.support();
		c.care();
	}
}
*/






/*
 * 8) Define a class "base1" with only parameterized constructor.
Derive a class "sub1" from "base1". This class should have following constructors
	a) Default
	b) one parameter
	c) two parameter
Now try to instantiate "sub1" , using any of the above mentioned constructors.


 */

/*
class base1{
	base1(int n){
		System.out.println("Inside parent constructor...");
	}
}

class sub1 extends base1{
	int n1,n2;
	
	sub1(){
		super(10);
		System.out.println("Inside child default constructor...");
	}
	
    sub1(int n1){
    	super(11);
		this.n1 = n1;
		System.out.println("Inside one parameter child constructor...");
	}
    sub1(int n1, int n2){
    	super(12);
    	this.n1 = n1;
    	this.n2 = n2;
    	System.out.println("Inside two parameter child constructor...");
     }
}

class main{
	public static void main(String[] args) {
		sub1 obj = new sub1(12,34);
	}
}

*/





/*
 * 
 * 9) create interface "Game" , have an abstract method "play()". 
 * from this interface implements classes like "Cricket" , "FootBall" and "Tennis".
Now Define one more class 
public class Demo with main function.
In this class have a static method "perform" which will take interface reference as parameter.inside "perform()" see to it that any child object passed ,its "play()" method should be invoked. Call "perform()" method from main function.


 * */
/*
class Cricket implements Game{
	public void play() {
		System.out.println("playing cricket...");
	}
	
}
class Football implements Game{
public void play() {
	System.out.println("playing football...");
	
	}
}
class tennis implements Game{
public void play() {
	System.out.println("playing tennis...");
	}
}

public class main{
	
	static void demo(Game ref) {
		ref.play();
	}
	
	public static void main(String[] args) {
		demo(new Cricket());
		demo(new Football());
		demo(new tennis());
		
	}
}

*/
