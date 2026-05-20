import java.util.*;
class Table{
	static int i=1;
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the Number");
	int num=sc.nextInt();
	table(num);
	}
	public static void table(int num){
	
		if(i<=10){
			System.out.println(i*num);
			i++;
			table(num);
		}
	}
}