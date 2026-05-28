import java.util.Scanner;
class SpyNumber{
public static void test(int a){
	int sum = 0;
	int prod = 1;
	while(a>0){
		sum += a%10;
		prod *= a%10;
		a/=10;

}
	if(sum == prod){
		System.out.println( " this is  Spy number");
}
	else{
		System.out.println(" this is  not Spy number");
}
}
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter a number:");
int a = sc.nextInt();
test(a);

}
}
