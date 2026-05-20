/*Q8. Create a recursive function that returns the sum of first N natural numbers.
Explanation:
Add current number with the sum of previous numbers.
Base condition: when N becomes 0, return 0.


Example: Input: N = 4	Output: 10
*/

import java.util.*;
class Rec_Sum_Upto_N{

	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the First Number");
	int num=sc.nextInt();	
	int re=getSum(num);
		System.out.println("Sum of  all number up to "+num+"  is "+re);
	}
	public static int getSum(int n){
		
		if(n==1){
			return 1;
		}
		

		return n+getSum(n-1);
	}
}