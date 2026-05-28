import java.util.Scanner;
class MultiTable8{
public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number");
	int n = sc.nextInt();
	System.out.println("Enter the number");
	int m = sc.nextInt();
	for(int i=1;i<=m ; i++){
		System.out.println(n + "*" + i +"="+ n*i);
}
}
}
