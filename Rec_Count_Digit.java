/*Q5. Write a Java method that takes an integer and returns the count of digits in that number.
Explanation
Divide the number by 10 repeatedly
Count how many times division happens
Return the count
Method Signature - static int countDigits(int num)
Input - num = 4567
Output - Digits = 4
*/


import java.util.*;
class Rec_Count_Digit{
	static int count=0;
	public static void main(String[] args){
	
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the First Number");
	int num=sc.nextInt();	
	int re=getCount(num);
		System.out.println("Count of Digits of Number is :"+re);
	}
	public static int getCount(int n){
		
		if(n==0){
			return count;
		}
		count++;

		return getCount(n/=10);
	}
}
	