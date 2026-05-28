// using if statement;
import java.util.Scanner;
class SumDivisible8{
	public static void test(int a,int b){
		int sum = a+b;
		if(sum%8 == 0){
			System.out.println("The sum is divisible by 8");
		}
	}
	public static void main(String[] args){
		System.out.println("Program starts");

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the value of a:");
		int a = scn.nextInt();
		System.out.println("Enter the value of b:");
		int b = scn.nextInt();
		test(a,b);
		scn.close();

		System.out.println("Program ends");
	}
}