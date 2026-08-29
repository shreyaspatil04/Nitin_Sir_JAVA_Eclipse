package Day_3;

import java.util.*;
/// scanner assignment
/// 

/*
// 1) accept marks from user. if marks are
> 75  display "Distinction"
> =60 and < =75 display "first class"
> =45 and < 60 display "second class"
>=35 and < 45 display "pass class"
<35 display "fail"
*/

/*
public class main {
 public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter marks from user : ");
	int marks = sc.nextInt();
	
	if(marks >= 75) {
		System.out.println("Distinction");
	}else if(marks<75 && marks >= 60) {
		System.out.println("First class");
	}else if(marks <60 && marks >= 45) {
		System.out.println("Second class");
	}else if(marks<45 && marks >= 35) {
		System.out.println("Pass class");
	}else if(marks < 35){
		System.out.println("Fail");
	}
	
 }
}
*/






/*
 * 2) accept a number and display whether it is divisible by 7 or not.
*/

/*
public class main{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number : ");
		int num = sc.nextInt();
		
		if(num % 7 == 0) {
			System.out.println("Yes number is divisible by 7");
		}else {
			System.out.println("No, number is not divisible by 7");
		}
	}
}
*/


/*
 *
 *
 * 3) accept a character and display (using if.. else ) whether it is vowel or not.

 * */

/*
public  class main{
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("Enter a character : ");
		char c = sc.next().charAt(0);
		
		if(c=='A' ||c=='E' ||c=='I'||c=='O'||c=='U'||c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
			System.out.println("Yes !! its a vowel");
		}else {
			System.out.println("No !! its not a vowel");
		}
		
	}
}
*/


// 4) accept 2 numbers and a character as operator ( + , - ,* , / , % ). Perform arithmetic according to the character entered.
/*
public class main{
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter number 1 :");
		int n1 = sc.nextInt();
		
		System.out.println("Enter number 2 : ");
		int n2 = sc.nextInt();
		
		
		System.out.println("Enter choice : '+', '-','*','%','/' ");
		char c =  sc.next().charAt(0);
		float ans ;
		
		 ans = switch(c) {
		case '+' ->   n1+n2;
		case '-' ->   n1-n2;
		case '/' ->  n1/n2;
		case '*' ->   n1*n2;
		case '%' ->   n1%n2;
		default ->{ System.out.println("Enter valid choice");
		                yield -1;
		            }
		 };
		 
		System.out.println("Ans is : "+ans);
}
}
*/

//accept a number and display its table using 
/*
while
do... while
for
*/

public class main {
	/*
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number : ");
		int n = sc.nextInt();
		
		int i=1;
		while(i<=10) {
			int ans = i*n;
			System.out.println(n+"*"+i+"="+ans);
			i++;
		}
	}
	*/
	
	
	//do... while
	
	/*
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number : ");
		int n = sc.nextInt();
		int i = 0;
		do{
			i++;
			int ans = n*i;
			System.out.println(n+"*"+i+"="+ans);
		}while(i<=9);
  }
}

*/
	/*
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number : ");
		int n = sc.nextInt();
		
		for(int i=1 ; i<=10 ; i++) {
			int ans = n*i;
			System.out.println(n+"*"+i+"="+ans);
		}
		
	}
	*/
	
	
	
	
	
	
	
	
	//accept numbers and display as long as user does not enter 0.
	/*
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
         int n ;
		do {
			System.out.println("Enter  number : ");
			 n = sc.nextInt();
			
		}while(n != 0);
		
		System.out.println("yeah you have selected 0");
	}
	*/
	
	
	
	//7) accept a number and display whether it is even , odd or zero.
/*
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		
		if(n%2==0 && n!=0) {
			System.out.println("Even");
		}else if(n%2==1) {
			System.out.println("Odd");
		}else if(n==0) {
			System.out.println("Zero");
		}		
	}
	*/
	
	
	
	//8) create int array of 5 elements and accept 5 values inside it. Now display all the numbers of array.

	/*
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int[]arr = new int[5];
		
		for(int i = 0 ; i<5 ;i++) {
			arr[i]= sc.nextInt();
		}
		
		for(int i = 0 ; i<5 ; i++) {
			System.out.print(arr[i]+" -> ");
		}
		
		
	}
	*/
	

	// 9) create int array of 5 elements and accept 5 values inside it. Now accept one more number and check whether that number is there inside array or not.

	/*
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
        int[]arr = new int[5];
		
        System.out.println("Enter 5 elements  in array...");
		for(int i = 0 ; i<5 ;i++) {
			arr[i]= sc.nextInt();
		}
		
		System.out.println("Enter number to check it is present in array or not..");
		int n = sc.nextInt();
		
		boolean ans = false;
		for(int i = 0 ; i<5 ;i++) {
			if(n==arr[i]) {
				ans = true;
				break;
			}else {
				ans = false;
			}
		}
		
		if(ans == true) {
			System.out.println("Yes element is present..");
		}else {
			System.out.println("No element is not present");
		}
		
		
	}
	*/
	
	
	
	//10) accept 5 numbers in an array and display their sum.
/*
     public static void main(String[] args) {
    	 Scanner sc = new Scanner(System.in);
 		
         int[]arr = new int[5];
 		
         System.out.println("Enter 5 elements  in array...");
 		for(int i = 0 ; i<5 ;i++) {
 			arr[i]= sc.nextInt();
 		}
 		
 		int sum = 0;
 		
 		for(int i = 0 ; i<5 ;i++) {
 			sum += arr[i];
 		}
 		
 		System.out.println(sum);
	}
	*/
	
	
	
	
	
	// 11) accept 5 numbers in an array and sort them in ascending order.
/*
	public static void main(String[] args) {
		int[]arr = {1,4,3,2,5};
		
		// insertion sort
		
		for(int i =0 ; i<5-1 ; i++) {
			
			for(int j=i+1 ; j>0 ; j--) {
				if(arr[j] < arr[j-1]) {
					int temp = arr[j];
					arr[j] = arr[j-1];
					arr[j-1]= temp;
				}
			}
		}
		
		System.out.println(Arrays.toString(arr));

	}
	
	*/
	
	
	
	//12) accept 2 numbers and display whether
	/*
	a) first number is greater
	b) second number is greater
	c) both are equal
*/
	/*
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter 1st number : ");
		int n1 = sc.nextInt();
		
		System.out.println("Enter 2nd number : ");
		int n2 = sc.nextInt();
		
		if(n1>n2) {
			System.out.println("1st number is highest...");
		}else if(n2>n1) {
			System.out.println("2nd number is highest...");
		}
	}
	*/
	
	
	// 13) accept 6 characters in an array and toggle them [ only if they are alphabets ]

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter 6 character : ");
		
		char[] arr = new char[6];
		
		for(int i = 0 ; i<6 ; i++) {
			arr[i] = sc.next().charAt(0);
		}
		
		for(int i=0 ; i<6 ; i++) {
			if(arr[i] >= 'A' && arr[i] <='Z' ) {
				arr[i] = (char)(arr[i]+32); 
			}else if(arr[i] >= 'a' && arr[i]<= 'z') {
				arr[i] = (char) (arr[i]-32);
			}
		}
		
		// print array 
		System.out.println(Arrays.toString(arr));
	}

	
	
	
	
	//14) display prime numbers from 2 to 20
  
	/*
	public static void main(String[] args) {
		
		for(int i = 2 ; i<= 20 ; i++) {
			if(is_Prime(i) == true) {
				System.out.println(i);
			}
		}
	}
	
	static boolean is_Prime(int n) {
		int num = n/2;
		
		for(int i =2 ;  i<= num ; i++) {
			if(n%i == 0) {
				return false;
			}
		}
		return true;
	}
	*/
	
	
	
	
	
	// 15) accept a number and display whether it is prime or not
	/*
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number to check it is a prime or not..");
		int n = sc.nextInt();
		
		if(is_Prime(n) == true) {
			System.out.println("Yes !! number is prime ");
		}else {
			System.out.println("No !! its not a prime number");
		}
	}
	
	static boolean is_Prime(int n) {
		int num = n/2;
		
		for(int i =2 ;  i<= num ; i++) {
			if(n%i == 0) {
				return false;
			}
		}
		return true;
	}
	*/
	
	
	// 16) accept 3 digit number and display whether it is armstrong or not.
	//[ A number is called as armstrong number if sum of cubes of digits of number is equal to the number itself ]

	/*
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		
		int size = String.valueOf(n).length();
		
		boolean ans = is_Armstrong(n , size);
		
		if(ans == true ) {
			System.out.println("Yes !! its an armstrong number..");
		}else {
			System.out.println("No !! its not an armstrong number..");
		}
		
	}
	
	static boolean is_Armstrong(int n , int size) {
		
		int temp = n;
		
		int r;
		int sum =0;
		
		while(temp>0) {
			r = temp%10;
			sum += Math.pow(r, size);
			temp = temp/10;
		}
		if(n == sum) {
			return true;
		}else {
			return false;
		}
	}

*/
}
