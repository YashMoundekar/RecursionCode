/*Q4. Write a method that takes two integers and returns the greater number.
Explanation
Compare both numbers
Return the larger one
Method Signature - static int findMax(int a, int b)

Input - a = 12, b = 20
Output - Maximum = 20
*/

import java.util.*;
class Rec_Max{
	public static void main(String[] args){
	
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the First Number");
	int num1=sc.nextInt();
	System.out.println("Enter the Second Number");
	int num2=sc.nextInt();
	
	int re=getMax(num1,num2);
		System.out.println("Maximum Number is :"+re);
	}
	public static int getMax(int n1,int n2){
		if(n1==0){
			return n2;
		}
		if(n2==0) return n1;
		
		return getMax(n1-1,n2-1)+1;
	}
}
			