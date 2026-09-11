package Abstraction_Interface_Assignment.Q_2;


/*
 * abstract class Beverages {

	// Defined
	public void addMilk() {

	}

	// abstract
	abstract void addIngredients();
}

class Coffee extends Beverages
{
	void addIngredients()
	{
		// ingredients for Coffee
	}
	// addMilk inherited
}
class Tea extends Beverages
{
	void addIngredients()
	{
		// ingredients for Tea
	}
	// addMilk inherited
}
class FruitJuice extends Beverages
{
	void addIngredients()
	{
		// ingredients for FruitJuice
	}
	// addMilk inherited
}

create Array of Beverages class and store all the child classes objects.
now traverse the array and invoke all the functions.
 */
public class Main {
 
   public static void main(String[] args) {
	   Bevarage arr[] = new Bevarage[3];
	   
	   arr[0]=new Coffee();
	   arr[1]=new Coffee();
	   arr[2]=new Coffee();
	   
	   for(int i =0 ; i<3 ; i++) {
		   arr[i].addMilk();
		   arr[i].addIngredients();
	   }
}
}

class Coffee extends Bevarage
{
	void addIngredients()
	{
		System.out.println("Adding coffee ingredient...");
	}
	// addMilk inherited
}

class FruitJuice extends Bevarage
{
	void addIngredients()
	{
		System.out.println("Adding FruitJuice ingredient...");
	}
	// addMilk inherited
}

