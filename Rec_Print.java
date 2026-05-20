/*Q6. Write a recursive function that prints numbers from 1 to N.
Explanation:
The function should print the current number.
It should call itself with the next number.
Stop when the number becomes greater than N.
Example:
 Input: N = 5
 Output: 1 2 3 4 5
 */


import java.util.*;

class Rec_Print {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        int n = sc.nextInt(); 
        printNum(n);
    }

    public static void printNum(int n){
        
        if(n == 0){
            return ;
        }
        printNum(n - 1);
        System.out.print(n + " ");
    }
}
	