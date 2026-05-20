/*Q1. Write a Java method that takes two integers as input and returns their sum.
Explanation
The method receives two numbers
It adds them
Returns the result to the main method
Method Signature - static int getSum(int a, int b)
Input - a = 10, b = 20
Output - Sum = 30
*/

import java.util.*;
class Rec_Sum{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the First Number");
		int num=sc.nextInt();
		System.out.println("Enter the Second Number");
		int num2=sc.nextInt();
		int result=getSum(num,num2);
		System.out.println("The sum of "+num+" and "+num2+" is "+result);
		
	}
	public static int getSum(int n1,int n2){
		if(n2==0){
			return n1;
		}
		return getSum(n1+1,n2-1);
	
	}
}
		