import java.util.Scanner;
class MaxNumber{
	public static void test(int a, int b) {
		if(a>b){
			System.out.println("a is the MaxNumber");
		}
		else{
			System.out.println("b:is the MaxNumber");

		}
		
	}
	public static void main(String[] args) {
		System.out.println("Program starts");

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the value a:");
		int a = scn.nextInt();
		System.out.println("Enter the value b:");
		int b = scn.nextInt();
		test(200,172);
		scn.close();

		System.out.println("Program ends");
	}
}