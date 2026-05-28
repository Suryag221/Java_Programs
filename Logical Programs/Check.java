// .Write a program that takes a number as input and determines if it's positive, negative, or zero.
import java.util.Scanner;
class Check{
	public static void test(int a){
		if(a<0){
			System.out.println(a +": a is Negative");
		}
		else if(a>0){
			System.out.println(a +" : a is Positive");
		}
		else{
			System.out.println(a +" : a is Zero");
		}

	}
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the value of a :");
		int a = scn.nextInt();
		test(a);
		scn.close();
	}
}