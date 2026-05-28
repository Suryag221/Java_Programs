import java.util.Scanner;
class PerfectSquare{
public static void test(int a){
	boolean flag = false;
	int i;
	for(i = 1; i <= a/2; i++){
		if(i*i == a){

		flag = true;
		break;
		
}	
}
	if(flag == true){
		System.out.println(i + " : is a perfect square");
}
	else{
		System.out.println("there is no perfect square");
}
}
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter a number:");
int a = sc.nextInt();
test(a);

}

}
