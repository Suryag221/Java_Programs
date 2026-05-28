import java.util.Scanner;
class DoubleCheck{
	public static void test(int a){
		if(a%2==0){
			if(a%5==0){
				System.out.println(a + ": is even and divide by 5");
			}
			else{
				System.out.println(a +": is even But Not divide by 5");
			}
		}
		else{
			System.out.println(a + ": Not even");
		}
	}
	public static void main(String [] args){
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the value of a :");
		int a = scn.nextInt();
		test(a);
		scn.close();
	}
}