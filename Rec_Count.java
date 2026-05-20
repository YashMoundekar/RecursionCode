/*Q9. Write a recursive function to count how many digits are present in a given number.
Explanation:
Remove the last digit using division (number / 10).
Increase count in each recursive call.
Stop when the number becomes 0.


Example: Input: 4567	 Output: 4
*/

import java.util.*;
class Rec_Count{
	static int count=0;
	public static void main(String[] args){
	
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the First Number");
	int num=sc.nextInt();	
	int re=getCount(num);
		System.out.println("Count of Digits of "+num +" is :"+re);
	}
	public static int getCount(int n){
		
		if(n==0){
			return count;
		}
		count++;

		return getCount(n/=10);
	}
}