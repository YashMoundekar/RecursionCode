/*Q2. Write a method that takes an integer and returns 1 if the number is even, otherwise returns 0.
Explanation
If number is divisible by 2 → Even
Else → Odd
Method returns an integer value
Method Signature - static int isEven(int num)
Input - num = 7 
Output - Odd
*/

import java.util.*;
class Rec_Odd_Even{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		int num=sc.nextInt();
		int re=getOddEven(num);
		if(re==1)
			System.out.println("The Number Odd");
		else if(re==0)
			System.out.println("The Number is Even");
	}
	
	public static int getOddEven(int n){
		if(n<=1){
			return n;
		}
		return getOddEven(n-=2);
	}
}