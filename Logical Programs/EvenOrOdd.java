// Check Even or Odd using %.
import java.util.Scanner;
class EvenOrOdd{

	public static void test(int a){
		if((a&1)==0){
			System.out.println( a +" is Even ");
		}
		else{
			System.out.println(a +"is Odd");
		}
	}

	public static void main(String[] args) {

		 Scanner scn = new Scanner(System.in);
		 System.out.println("Enter the value:");
		 int a = scn.nextInt();
		 scn.close();
		 test(a);
	}
}