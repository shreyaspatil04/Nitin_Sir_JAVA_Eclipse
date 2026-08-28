// control flow assignment

package Day_1;
import java.util.*;

public class Main {
/*
//1)	display a table of a particular number 

    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	
    	System.out.println("Enter a number");
    	int n = sc.nextInt();
    	
    	for(int i = 1 ; i<= 10 ; i++) {
    		int ans ;
    		
    		ans = i*n;
    		System.out.println(n+" * "+i+" = "+ans);
    		
    	}
    			
    }
    */
	
	
	
	/*
	//declare two numbers and one operator as a character. e.g. '+'
	//using switch... case check which operator is declared and accordingly perform the action.
	
	public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	
    	System.out.println("Enter number 1 : ");
    	int n1 = sc.nextInt();
    	
    	System.out.println("Enter number 2 : ");
    	int n2 = sc.nextInt();
    	
    	System.out.println("Enter a choice :"
    			          +"'+','-','*','/','%'");
    	
    	char ch = sc.next().charAt(0);
    	
    	switch (ch) {
    		
    		case '+' :{
    			System.out.println("Addition is "+(n1+n2));
    			break;
    		}
    		
    		case '-' : {
    			System.out.println("Subtraction  is "+(n1-n2));
    			break;
    		}
    		
    		case '*' : {
    			System.out.println("Multiplication is "+(n1*n2));
    			break;
    		}
    		
    		case '/' : {
    			System.out.println("Division is "+(n1/n2));
    			break;
    		}
    		case '%' : {
    			System.out.println("Remainder is "+(n1%n2));
    			break;
    		}
    		default : {
    			System.out.println("Invalid choice ....");
    		}
    		
    		}      
    	
	}
	*/
	
	/*
	
	//3)	Display numbers  1 to 10 using loop

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
		}
	}
	*/
	
	
	
	/*
	//Display numbers from 3 to 30 except number 24  using loop.

	public static void main(String[] args) {
		
	   for (int i = 3; i <= 30; i++) {
		   if(i == 24) {
			   continue;
		   }
		System.out.println(i);
	 }
	}
	*/
	
	
	/*
	
	// 5)	Using if…….else if….  Else,  display whether result is  fail, pass, second class , 
	// first class, Distinction etc.  

    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Marks : ");
		int marks = sc.nextInt();
		
		if(marks >= 90 ) {
			System.out.println("Distinction");
		}else if(marks<= 89 && marks >= 75 ) {
			System.out.println("First class");
		}else if(marks<= 74 && marks >= 60) {
			System.out.println("Second Class");
		}else if(marks<= 59 && marks >= 35) {
			System.out.println("Passs....");
		}else {
			System.out.println("Fail..");
		}
	}
	*/
	
	
	/*
	
	// 6) display all prime numbers between 3 to 30

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		for(int i=3 ; i<= 30 ; i++) {
			if(is_prime(i)== true) {
				System.out.println(i);
			}
		}
	}
	
	static  boolean is_prime(int n) {
		int num = n/2;
		
		for(int i=2 ; i<= num ; i++) {
			if(n%i==0) {
				return false;
			}
		}
		
		return true;
	}
	
	*/
	
	
	
	
	/*
	
	
	/*
	// 7) using nested for loop display following :
A  a
A  b
A  c

B  a
B  b
B  c

C  a
C  b
C  c

*/
	/*
	public static void main(String[] args) {
		for(int i = 97 ; i<= 99 ; i++) {
			
			for(int j = 97 ; j<=99 ; j++) {
				char c = (char) (i-32);
				char d = (char) j;
				System.out.println(c+"  "+d);
			}
			System.out.println();
			}
			
		}
	
  */
	
	
	/*
	
	// 8) accept a number and display whether it is prime or not.

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number to check it is prime or not ..");
		int n = sc.nextInt();
		
		if(is_prime(n) == true) {
			System.out.println("Yes !! its a prime Number...");
		}else {
			System.out.println("No !! its not a prime number...");
		}
	}
	
	static boolean is_prime(int n) {
		int num = n/2;
		
		for(int i = 2 ; i<= num ; i++) {
			if(n%i == 0) {
				return false;
			}
		}
		return true;
	}
	*/
	
	
// 	9)   pattern 1
	
	 
	 /*
	  
    * 
   * * 
  * * * 
 * * * * 
* * * * *
 
*/

	/*
	 static void main() {
	        for (int i = 1; i <=5 ; i++) {
	            // print blank spaces
	            for (int j = 5-i; j >= 1 ; j--) {
	                System.out.print(" ");
	            }
	            for (int j = 1; j <=i ; j++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }
	    }
	    
	    
 // pattern 2 
	   
 * * * * * 
 * * * * 
  * * * 
   * * 
    * 
    static void main() {
        for (int i = 1; i <= 5 ; i++) {

            // print  blank spaces
            for (int j = 1; j <i ; j++) {
                System.out.print(" ");
            }
            // print star
            for (int k = 0; k <= 5-i ; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    
    pattern - 3 : 
    
    * 
   * * 
  * * * 
 * * * * 
  * * * 
   * * 
    * 
	    
	    */
	/*
	static void main() {
        for (int i = 1; i <= 5 ; i++) {
            // print blank spaces
            for (int j = 5-i; j >=1 ; j--) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i  ; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // lower part

        for (int i = 5-1; i>=1 ; i--) {

            // print blank spaces
            for (int j = i ; j<5; j++) {
                System.out.print(" ");
            }

            // print star
            for (int k = 1; k <= i ; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }

*/
	
	
	/*
	/*
	// 10) display all twin prime numbers between 1 to 50
Twin prime numbers are a pair of prime numbers whose difference is exactly 2.
	e.g.
		(3,5)
		(5,7)	
		(11,13)
		(17,19)
		(29, 31) 
		(41, 43)
		*/ 
	/*
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a range :");
		int n = sc.nextInt();
				
				for(int i =2 ; i<= n-2 ; i++) {
					if(is_prime(i) && is_prime(i+2)) {
						System.out.println("["+(i)+","+(i+2)+"]");
					}
				}
	}
	static boolean is_prime(int n) {
		int num = n/2;
		
		for(int i = 2 ; i<= num ; i++) {
			if(n%i == 0) {
				return false;
			}
		}
		return true;
	}
	
	
	*/
	
	/*
	
	//11)
	accept a number and print whether it is special or not
	a special number is the one where
		total of all the digit's factorial becomes the number itself.
	e.g.
	145
	1's factorial - 1
	4's factorial  - 24
	5's factorial 120 
		Total 145  which is same as the target number i.e. 145
*/
	/*
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter a Number to check it is special or not : ");
		int n = sc.nextInt();
		
		if(is_Special(n) == true) {
			System.out.println("Yes !! it is a Special number...");
		}else {
			System.out.println("No!! its not a special number...");
		}
	}
	
	static boolean is_Special(int n) {
		
		int temp = n;
		int r;
		int sum = 0;
		
		while(temp>0) {
			r = temp%10;
			sum += find_factorial(r);
			temp = temp/10;
	   }
		
		if(sum == n) {
			return true;
		}
		return false;
	}
	
	
	static int find_factorial(int n) {
		int fact = 1;
		
		for (int i = n ; i>1 ; i--) {
			fact = fact * i;
		}
		
		return fact;
	}
	
	*/
	
	
	
	/*
	
	
	
	
	// 12) display all prime numbers between 1 to 50
	
	public static void main(String[] args) {
		for(int i= 2 ; i<=50 ; i++) {
			if(is_Prime(i) == true) {
				System.out.println(i);
			}
		}
	}
	
	static boolean is_Prime(int n) {
		int num = n/2;
		
		for(int i = 2 ; i<= num ; i++) {
			if(n%i == 0) {
				return false;
			}
		}
		return true;
	}
	
	
	*/
	
	
	
	//
	/*
	 13) print the following pattern using one for loop only   
	 
       12345
       2345
       345
       45
       5
       
       // using single loop
       
	 
   static void main() {
        int n=5;
        int count=1;
        for(int row=1;row<=n;){
            if(count<=n){
                System.out.print(count++);
            }else if(row<n){
                count=++row;
                System.out.println();
            }
        }
    }
	
	
	*/
	
	
	// 14  second highest 
	
	
	
	
// 15) print the following pattern	....
	
/*



A
ABA
ABCBA
ABCDCBA

*/
	/*
	public static void main(String[] args) {
		for(int i = 1 ; i<=4 ; i++) {
			
			// inner part
			for(int j = 0 ; j<i; j++) {
				char c = (char) (65+j);
				System.out.print(c);
			}
			
			for(int k = i-1 ; k<=)
			System.out.println();
		}
	}
	*/
	
	
	
	
	/*
	 print the following pattern using only one loop:    
1
121
12321
1234321
	 */
	/*
	public static void main(String[] args) {
		int square = 1;
		for(int i= 1 ; i<= 4 ; i++) {
			System.out.println(square * square);
			square = (square*10)+1;
		}
	}
	
	*/
	
	
	/*
	public static void main(String[] args) {
		for(int i = 1 ; i<= 4 ; i++) {
			
			// first part
			for(int j = 1; j<=i ; j++) {
				System.out.print(j);
			}
			
			// second part
			for(int k= i-1 ; k>=1 ; k--) {
				System.out.print(k);
			}
			System.out.println();
		}
	}
	*/
	
	
	/*
	
	//17)  display first 10 fibonacii numbers

	public static void main(String[] args) {
		int a = 0;
		int b = 1;
		
		for(int i = 0 ; i<= 10 ; i++) {
			System.out.print(a+" ");
			
			int c = a+b;
			    a=b;
			    b=c;
		}
	}
	*/
	
	
	/*
	
	//18) accept a number and display fibonacii numbers till that number
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number : ");
		int n = sc.nextInt();
		
		int a = 0;
		int b = 1;
		
		for(int i = 0 ; i<= n ; i++) {
			System.out.print(a+" -> ");
			
			int c = a+b;
			a=b;
			b=c;
		}
	}
	*/
	
	
	
	
	// arithmetic operator assignment
	
	/*
	// 1) accept two numbers and add them.
	2) accept two numbers and subtract them.
	3) accept two numbers and multiply them.
	4) accept two numbers and devide them.
	5) accept two numbers and check whether first number is greater or second number is greater or they are equal.
	6) accept a number and check whether it is divisible by 3 or not.

	*/
	
	
	/*
	//1
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number 1 : ");
		int n1= sc.nextInt();
		
		System.out.println("Enter number 2 : ");
		int n2= sc.nextInt();
		
		int c = n1+n2;
		
		System.out.println("Answer is : "+c);
	}
	
	*/
	
	/*
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number 1 : ");
		int n1= sc.nextInt();
		
		System.out.println("Enter number 2 : ");
		int n2= sc.nextInt();
		
		int c = n1-n2;
		
		System.out.println("Answer is : "+c);
	}
	
	*/
	
	
	/*
	
	// 3 Multiply
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number 1 : ");
		int n1= sc.nextInt();
		
		System.out.println("Enter number 2 : ");
		int n2= sc.nextInt();
		
		int c = n1*n2;
		
		System.out.println("Answer is : "+c);
	}
	*/
	
	
	/*
	// 4
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number 1 : ");
		int n1= sc.nextInt();
		
		System.out.println("Enter number 2 : ");
		int n2= sc.nextInt();
		
		int c = n1/n2;
		
		System.out.println("Answer is : "+c);
	}
	*/
	
	
	
	/*
	// 5
	
	public static void main(String[] args) {
	//	accept two numbers and check whether first number is greater or second number is greater or they are equal.
		
Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number 1 : ");
		int n1= sc.nextInt();
		
		System.out.println("Enter number 2 : ");
		int n2= sc.nextInt();
		
		if(n1>n2) {
			System.out.println("n1 is greater");
		}else if(n2> n1){
			System.out.println("n2 is greater");
		}else {
			System.out.println("both are equal");
		}
		
	}
	
	*/
	
	
	
	/*
	
	// 6 accept a number and check whether it is divisible by 3 or not.
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Number : ");
		int n1= sc.nextInt();
		
		if(n1 % 3 == 0) {
			System.out.println("Yes ! divisible by 3 ");
		}else {
			System.out.println("No ! its not divisible by 3 ");
		}
		
	}
	
	*/
	
	
	
	
	
	
	
	/*
	
	// some more loops....
	1.
	Write a Java program to print numbers from 1 to 100, but stop printing when the number becomes 50.

	2.
	Write a Java program to print numbers from 1 to N, but stop if a number divisible by 7 is encountered.

	3.
	Write a Java program to keep accepting numbers from the user until the user enters 0.

	4.

	Write a Java program to print natural numbers but stop when the sum exceeds 100.
	[ Meaning:
	•	You start printing natural numbers:
	1, 2, 3, 4, 5, …
	•	At the same time, you keep adding them to a running sum.
	•	The moment the sum becomes greater than 100, you stop printing further numbers.
	]

	5.
	Write a Java program that prints numbers from 1 to 20, but stops when a number divisible by 4 and 6 is found.

	6.

	Write a Java program to print numbers from 1 to 10, but skip printing 5 using continue.

	7.
	Write a Java program to print numbers from 1 to 20, but skip all even numbers.

	8.
	Write a Java program to print numbers from 1 to 30, but skip numbers divisible by 3.

	9.
	Write a Java program to print numbers from 1 to N, but skip numbers divisible by both 4 and 5.
	________________________________________
	5.
	Write a Java program to print all numbers from 1 to 50, but skip multiples of 10.

	[ that means any number if you devide by 10  remainder should not be 0 ]

	6.
	Write a Java program to accept 10 numbers from the user and skip negative numbers while printing.

	7.

	Write a Java program to print only odd numbers from a user-given range using continue.

	8.
	Write a Java program to accept marks of students and skip invalid marks (less than 0 or greater than 100).


	9. Write a Java program to print numbers from 1 to 100, skipping:
		Numbers divisible by 3
		Numbers divisible by 7


	10.
	Write a Java program to print numbers from 1 to N, skipping numbers that end with digit 5.

	[ means if we devide by 10 remainder shouldn't be  5 ]


	11. Write a Java program to print numbers from 1 to 50, without prime numbers.


	12.
	Write a Java program to accept numbers until the user enters -1, and skip numbers divisible by 5.

	13. Write a Java program using a while loop to print numbers from 1 to 20, skipping numbers divisible by 4.


	14. Write a Java program using a do-while loop to print numbers from 1 to 15, skipping multiples of 3.

	15.
	Write a Java program using a for loop to print numbers from 1 to 25, skipping perfect squares.
	[   1 = 1 × 1 
	  4 = 2 × 2 
	  9 = 3 × 3 
	 16 = 4 × 4 
	  25 = 5 × 5 
	]

	16.
	Write a Java program using any loop to print characters from A to Z, skipping vowels using continue.

	17. Write a Java program to print numbers from 1 to 50, but skip numbers where sum of digits is even.

	/*
	 * Write a Java program to print numbers from 1 to 50,
	 * but skip numbers where sum of digits is even.
	 

	1
	3
	5
	7
	9
	10
	12
	14
	16
	18
	21
	23
	25
	27
	29
	30
	32
	34
	36
	38
	41
	43
	45
	47
	49
	50

	*/
	
	
	/*
	 * 
	 * 
	// 1.
	Write a Java program to print numbers from 1 to 100, but stop printing when the number becomes 50.
*/
	/*
	public static void main(String[] args) {
		
		for(int i =1 ; i<=100 ; i++) {
			if(i== 50) {
				continue;
			}
			System.out.println(i);
		}
	}
	
	*/
	
	/*
  public static void main(String[] args) {
	
	  Scanner sc = new Scanner(System.in);
	  
	 System.out.println("Enter 1st number : ");
	 int n1 = sc.nextInt();
	 
	 System.out.println("Enter 2nd number : ");
	 int n2 = sc.nextInt();
	  
	  System.out.println("enter choice "
	  		             + "'*', '+', '-'"
	  		             + " , '/' , '%' ");
	  
	   char c=  sc.next().charAt(0);
	  
	    int ans = switch(c) {
	    case '+' -> n1+n2;
	    case '*' ->{ System.out.println("Multiplication is : "); 
	                yield n1*n2;
	                 }
	    case '/' -> n1/n2;
	    case '%' -> n1%n2;
	    case '-' -> n1-n2;
	    default ->{ System.out.println("Enter valid choice");
	    	      yield -1;
	               }
	    };
	    
	    System.out.println(ans);
	  
}
*/
}
