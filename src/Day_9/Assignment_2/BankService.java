package Day_9.Assignment_2;

public class BankService {

	void withdraw_Money(int amount) {
		BankAccount b1 = new BankAccount();
		
		try {
			b1.withdraw(amount);
		}catch(InsufficientBalanceException e) {
			System.out.println(e);
			
		}finally {
			System.out.println("Thank u...");
		}
	}
}
