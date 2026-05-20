/*Q10. Write a recursive function to reverse a given number.
Explanation:
Take the last digit and place it in reverse order.
Continue recursion by removing the last digit.
Stop when the number becomes 0.
Example: Input: 123		 Output: 321
*/



import java.util.*;
class Rec_Reverse{
	static int rev=0;
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the First Number");
	int num=sc.nextInt();	
	int re=getRev(num);
		System.out.println("Sum of  all number up to "+num+"  is "+re);
	}
	public static int getRev(int n){
		
		if(n==0){
			return rev;
		}
		   int digit = n % 10;
			rev = rev * 10 + digit;

		return getRev(n/10);
	}
}