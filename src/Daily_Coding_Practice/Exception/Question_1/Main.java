package Daily_Coding_Practice.Exception.Question_1;



// password error
public class Main {
public static void main(String[] args) {
	
	PassWordValidator p1 = new PassWordValidator();
	
	try {
		p1.check_string("tuw");
	}catch(InvalidPasswordFormat e) {
		System.out.println(e);
	}
	
}
}
