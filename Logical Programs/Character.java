//Write a program to find the given character X is an Alphabet, Digit, or Special Character by utilizing else-if ladder 
import java.util.Scanner;
class Character{
	public static void test(char X) {
		if(X>='a' && X<='z' || X>='A' && X<='Z' ) {
			System.out.println(X + ": is the Alphabet");
		}
		else if(X>='0'&& X<='9'){
			System.out.println(X +"is the Digit");
		}
		else{
			System.out.println(X +"is the Special Character");
		}
		
	}
	public static void main(String[] args) {
		System.out.println("Program starts");
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the Character value:");
		char X = scn.next().charAt(0);
		scn.close();

		test(X);
		System.out.println("Program ends");
	}
}