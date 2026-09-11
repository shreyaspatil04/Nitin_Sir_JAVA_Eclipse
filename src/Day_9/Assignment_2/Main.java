package Day_9.Assignment_2;


/*
 *Assignment 2 — Checked Exception Using throws (Bank Withdrawal)
Define your exception class
Define exception class InsufficientBalanceException
(InsufficientBalanceException.java)
This should be a checked exception.

Define a class
Define class BankAccount
(BankAccount.java)
In this class define:
void withdraw(int amount)
Instructions:
• Assume initial balance = 5000
• If withdrawal amount is greater than balance, raise exception with message:
Insufficient balance
• Otherwise deduct the amount and print:
Withdrawal successful
• This method should declare the exception using throws
• This method should not handle the exception.

Define another class
Define class BankService
(BankService.java)
In this class:
• Create an object of BankAccount
• Call the withdraw() method
• Declare the exception using throws.
________________________________________
Define main class
Define class BankApp
(BankApp.java)
In this class:
• Create object of BankService
• Call its method
• Handle the exception using try–catch.

 */
public class Main {
	public static void main(String[] args) {
		
		BankService b = new BankService();
		b.withdraw_Money(5000);
	}
}
