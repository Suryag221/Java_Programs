import java.util.Scanner;
class WeekNumber{
	public static void test(int a){
		switch(a){
		case 1: System.out.println("Hyyy its Sunday");
			break;
		case 2 : System.out.println("Hyy its Monday");
			break;
		case 3 : System.out.println("Hyy its Tuesday");
			break;
		case 4 : System.out.println("Hyy its Wednesday");
			break;
		case 5 : System.out.println("Hyy its Thursday");
			break;
		case 6: System.out.println("Hyy its Friday");
			break;
		case 7 : System.out.println("Hyy its Saturday");
			break;
		default : System.out.println("No Week");
		}
	}
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the value:");
		int a = scn.nextInt();
		test(a);
		scn.close();

	}
}