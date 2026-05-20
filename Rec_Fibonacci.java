/*Q7. Write a recursive function to calculate the factorial of a given number.
Explanation:
Factorial of n is n * factorial(n-1).
Base condition: factorial of 0 or 1 is 1.


Example: Input: 5		Output: 120
*/

import java.util.*;
class Rec_Factorial{

	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the First Number");
	int num=sc.nextInt();	
	int re=getFib(num);
		System.out.println("Factorial of "+num+" is "+re);
	}
	public static int getFib(int n){
		
		if(n==0 || n==1){
			return 1;
		}
		

		return n*getFib(n-1);
	}
}