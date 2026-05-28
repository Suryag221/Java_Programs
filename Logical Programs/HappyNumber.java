import java.util.Scanner;
class HappyNumber{
public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value:");
	int n = sc.nextInt();
	while(true){
		int sum=0;
		while(n>0){
			int rem = n%10;
			sum+=rem*rem;
			n/=10;
		}
		n=sum;
	if(sum==1){
		System.out.println("Happy Number");
		break;
}
	else if(sum==4){
		System.out.println("Not Happy Number");
}


	}
	
	
}
}
