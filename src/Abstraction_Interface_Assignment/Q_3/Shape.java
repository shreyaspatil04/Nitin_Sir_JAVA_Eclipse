package Abstraction_Interface_Assignment.Q_3;

/*
 * * create abstract class "Shape" with
	a contract "draw()" and concrete behaviour "show()"
 */
public abstract class Shape {
	abstract public void draw();
     void show() {
    	 System.out.println("Showing shape....");
     }
}
