/*Q3. Write a Java method that accepts a number and returns its square 
Explanation
Square means number × number
The method calculates and returns the result
Method Signature - static int square(int n)
Input - n = 5
Output - Square = 25
*/
import java.util.*;
class Rec_Square{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		int num=sc.nextInt();
		
		int r=getSqusre(num);
		System.out.println("The Square of "+num+" is "+r);
	}
	public static int getSqusre(int n){
		if(n==0){
			return 0;
		}
		return getSqusre(n-1)+(2*n-1);
	}
}