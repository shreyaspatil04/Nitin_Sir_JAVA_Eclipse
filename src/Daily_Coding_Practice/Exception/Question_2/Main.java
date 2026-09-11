package Daily_Coding_Practice.Exception.Question_2;

public class Main {
public static void main(String[] args) {
	
	Age_Checker a1 = new Age_Checker();
	try {
		a1.Check_your_Age(13);
	} catch (Invalid_Age_Exception e) {
		System.out.println(e);
	}
}
}
