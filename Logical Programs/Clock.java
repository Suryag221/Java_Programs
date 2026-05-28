import java.util.Scanner;
class Clock{
	public static void test(double a){
		if(a>=1 && a<=5){
			System.out.println("Good EarlyMorning");
		}
		else if(a>=6 && a<=10){
			System.out.println("Good Morning");
		}
		else if(a>=11 && a<=15){
			System.out.println("Good Afternoon");
		}
		else if(a>=16 && a<=19){
			System.out.println("Good Evening");
		}
		else if(a>=18 && a<=24 || (a>=0 && a<5)) {
			System.out.println("Good Night");
		}
		else{
			System.out.println("Invalid Input");
		}
	}
	public static void main(String[] args){
		System.out.println("Program starts");

		Scanner scn = new Scanner(System.in);

		System.out.println("Enter the value of a :");
		double a = scn.nextDouble();
		test(a);

		scn.close();
		System.out.println("Program ends");
	}
}