package Day_9;

public class Calculator {
	
	public long conversion(int n) throws MyArithException{
		if(n==0) {
			throw new MyArithException("Value can't be zero...");
		}
		if(n<0) {
			throw new MyArithException("Value can't be negative...");
		}
		
		return (long)n;
	}
}
