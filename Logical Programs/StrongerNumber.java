import java.util.Scanner;
class StrongerNumber{
public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value:");
	int a = sc.nextInt();
	int temp = a;
	int sum=0;
	while(a>0){
		int rem = a%10;
		int fact =1;
		for(int i=1;i<=rem;i++){
			fact*=i;
		}
		sum+=fact;
		a/=10;
	}
	if(sum==temp){
		System.out.println(a + ": is Stronger Number");
	}
	else{
		System.out.println(a + ": is not Stronger Number");
	}

}
}