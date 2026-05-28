import java.util.Scanner;
class SwitchDemo{

	public static void test(int a){
		switch(a){
		case 1 : System.out.println("Good Morning");
			break;
		case 2 : System.out.println("Good Afternoon");
			break;
		case 3: System.out.println("Good Evening");
		    break;
		case 4: System.out.println("Good Night");
		break;
		default: System.out.println("Good Bye");	
		}
	}
	public static void main(String[] args) {
		System.out.println("Program starts");
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the value:");
		int a = scn.nextInt();
		test(a);
		scn.close();
		System.out.println("Program ends");
	}
}