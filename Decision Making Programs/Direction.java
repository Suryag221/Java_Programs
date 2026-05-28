import java.util.Scanner;
class Direction{
	public static void test(String str){
		switch(str){
		case "north": System.out.println("You are heading north.");
			break;
		case "south" : System.out.println("You are heading south.");	
			break;
		case "east" : System.out.println("You are heading east.");
		break;
		case "west" : System.out.println("You are heading west.");	
			break;
		default : System.out.println("No Direction");	
		}
	}
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the Direction:");
		String str = scn.next();
		str = str.toLowerCase();
		test(str);
		scn.close();

	}
}