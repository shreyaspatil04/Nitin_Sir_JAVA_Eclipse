package Day_9.Assignment_2;

public class BankAccount   {
	 private int balance = 5000;
	void withdraw(int amount) throws InsufficientBalanceException{
	 
		if(balance < amount) {
			throw new InsufficientBalanceException("Insufficient Balance");
		}
		int ans = balance - amount ;
		System.out.println(ans);
	}
}
