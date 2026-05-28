//Write a program that takes three inputs from the user and checks how many of these inputs are even. Depending on the number of even inputs, the program should perform different operations:
//   
//1. If only one input is even, the program should print that even number.
//2. If two inputs are even, the program should print the sum of the two even numbers.
//3. If all three inputs are even, the program should print the product of all three numbers.
//4. If no input is even, the program should print 0.

import java.util.Scanner;
class EvenCal{
	public static void test(int a, int b, int c) {
		if(a%2==0 && b%2==0 && c%2==0){
			System.out.println(a*b*c);
		}
		else if(a%2==0 && b% 2==0 ){
			System.out.println(a+b);
		}
		else if(b%2==0 && c%2==0){
			System.out.println(b+c);
		}
		else if(a%2==0 && c%2==0){
			System.out.println(a+c);
		}
		else if(a%2==0 || b%2==0 || c%2==0){
			System.out.println("Even Number");
		}
		else{
			System.out.println(0);
		}
		
	}
	public static void main(String[] args) {
			System.out.println("Program starts");
			Scanner scn = new Scanner(System.in);
			System.out.println("Enter the value a:");
			int a = scn.nextInt();
			System.out.println("Enter the value b:");
			int b = scn.nextInt();
			System.out.println("Enter the value c:");
			int c = scn.nextInt();
			test(a,b,c);
			scn.close();
			System.out.println("Program ends");
		}
	}