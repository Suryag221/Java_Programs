import java.util.Scanner;
class MagicNumber{
public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value:");
	int n = sc.nextInt();
	while (n>9){
		int sum =0;
		while(n>0){
			int rem = n%10;
			sum+=rem;
			n/=10;
		}
		n=sum;
	}
	if(n==1){
		System.out.println("Magic");
	}
	else{
		System.out.println("Not Magic");
	}
}
}