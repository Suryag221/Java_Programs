import java.util.Scanner;
class MiniCalculator{
	public static void test(int a, int b , char c){
		switch(c){
		case '+' : System.out.println(a+b);
			break;
		case '-' : System.out.println(a-b);
			break;
		case '*' : System.out.println(a*b);
			break;
		case '/' : System.out.println(a/b);
			break;
		case '%' : System.out.println(a%b);
			break;
		default : System.out.println("Invalid Input");
		}
	}
	public static void main (String [] args){

		System.out.println("Program starts");

		Scanner scn = new Scanner(System.in);

		System.out.println("Enter the value a:");
		int a = scn.nextInt();
		System.out.println("Enter the value b:");
		int b = scn.nextInt();
		System.out.println("Enter the Operators(+,-,*,/) :");
		char c = scn.next().charAt(0);
		test(a,b,c);
		scn.close();
		System.out.println("Program ends");
	}
}