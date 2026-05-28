//Write a program to find the maximum among three numbers, utilize else-if ladder
import java.util.Scanner;
class Larger{
	public static void test( int a, int b, int c){
		if(a>b && a>c){
			System.out.println(a +":a is the MaxNumber");
		}
		else if(b>a && b>c){
			System.out.println(b +": b is the MaxNumber");
		}
		else{
			System.out.println(c+": c is the MaxNumber");
		}
	}
	public static void main(String[] args) {
		System.out.println("Program starts");

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the value of a:");
		int a = scn.nextInt();
		System.out.println("Enter the value of b:");
		int b = scn.nextInt();
		System.out.println("Enter the value of c:");
		int c = scn.nextInt();

		test(a,b,c);
		scn.close();
		
		System.out.println("Program ends");
		
	}
}