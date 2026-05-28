import java.util.Scanner;
class Grade{
	public static void test(char ch){
		switch(ch){
		case'A': System.out.println("Excellent!");
			break;
		case'B' : System.out.println("Good job!");
			break;
		case'C' : System.out.println("Passing grade.");
			break;
		case'D' : System.out.println("Needs improvement.");
			break;
		case 'E' : System.out.println("Fail");
			break;
		default : System.out.println("No grade");
		}
	}
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the Grade:");
		char a = scn.next().charAt(0);
		test(a);
		scn.close();
	}
}