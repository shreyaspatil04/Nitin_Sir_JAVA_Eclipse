package Abstraction_Interface_Assignment.Q_3;

/*
 * create abstract class "Shape" with
	a contract "draw()" and concrete behaviour "show()"

create 3 child classes
	Triangle, Rectangle and Circle

define a class "ShapeDemo" with main
inside main create an array of "Shape" of 3 elements. Store all the child class objects inside the array, traverse it and invoke "draw()" and "show()" methods polymorphically.

 */
public class Main {
public static void main(String[] args) {
	Shape arr[] = new Shape[3];
	
	arr[0]=new Triangle();
	arr[1]=new Circle();
	arr[2]=new Rectangle();
	
	for(int i=0; i<3 ; i++) {
		arr[i].draw();
	}
   }
}


class Triangle extends Shape{

	@Override
	public void draw() {
		System.out.println("Drawing Triangle....");
	}
}


class Circle extends Shape{
	@Override
	public void draw() {
		System.out.println("Drawing Circle....");
	}
}

class Rectangle extends Shape{
	@Override
	public void draw() {
		System.out.println("Drawing Rectangle....");
	}
}


