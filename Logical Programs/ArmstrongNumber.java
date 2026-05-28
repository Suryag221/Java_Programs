import java.util.Scanner;
class ArmstrongNumber{
public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value:");
	int a = sc.nextInt();
	int count =0,temp = a,sum =0;
	while(a>0){
		a/=10;
		count++;
	}
	a = temp;
	while(a>0){
		int rem = a%10;
		int pow =1;
		for(int i=1;i<=count;i++){
			pow*=rem;
		}
		sum+=pow;
		a/=10;
	}
	if(sum==temp){
		System.out.println("Armstrong Number");
	}
	else{
		System.out.println("Not Armstrong Number");
	}
}
}