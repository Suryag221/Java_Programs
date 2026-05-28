import java.util.Scanner;
class VendingMachine{
	public static void test(int a, int b){
		if(a==1){
    System.out.println("you Choosen Coffee");
    switch(b){
        case 1: System.out.println("small coffee is RS:20"); break;
        case 2: System.out.println("Medium coffee is RS:25"); break;
        case 3: System.out.println("Large coffee is RS:30"); break;
        default : System.out.println("Invalid choice");
    }
}
else if(a==2){
    System.out.println("you Choosen Tea");
    switch(b){
        case 1: System.out.println("Small Tea is RS:10"); break;
        case 2: System.out.println("Medium Tea is RS:20"); break;
        case 3: System.out.println("Large Tea is RS:30"); break;
        default : System.out.println("Invalid choice");
    }
}
else if(a==3){
    System.out.println("you Choosen Soda");
    switch(b){
        case 1: System.out.println("Small Soda is RS:10"); break;
        case 2: System.out.println("Medium Soda is RS:20"); break;
        case 3: System.out.println("Large Soda is RS:30"); break;
        default : System.out.println("Invalid choice");
    }
}
	}
	public static void main(String []args){
		Scanner scn = new Scanner(System.in);
		System.out.println("//Choose your Beverage Type//");
		System.out.println("1.coffee");
        System.out.println("2.Tea ");
        System.out.println("3.Soda");
        System.out.println("Enter your Beverage number:");
		int a = scn.nextInt();
		System.out.println("1.small");
	    System.out.println("2.Medium");
	    System.out.println("3.Large");
	    int b = scn.nextInt();
	    test(a,b);
	    scn.close();	
	}
}
