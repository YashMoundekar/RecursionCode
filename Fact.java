import java.util.*;

class Fact{
	static int temp=1;
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		int num=sc.nextInt();
		Cal(num);
	}
	public static void Cal(int num){
		if(num!=0){
			temp=temp*num;
			num--;
			Cal(num);
		}
		else{
			System.out.println(temp);
		}
	}
}
			