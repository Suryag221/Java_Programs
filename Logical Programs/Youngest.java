import java.util.Scanner;
class Youngest{
	public static void test(int a, int b, int c) {
		if(a<b && a<c){
			System.out.println(a +": Ramu is the Youngest");
		}
		else if(b<c && b<a){
			System.out.println(b +":Raghu is the youngest");
		}
		else{
			System.out.println(c +": Raju is the Youngest");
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