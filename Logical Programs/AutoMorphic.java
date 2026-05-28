import java.util.Scanner;
class AutoMorphic{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int square = n*n;
Boolean flag=true;
while(n>0){
	if(n%10!=square%10){
		flag = false;
		break;
		
}
	else{
		
		n/=10;
		square/=10;
		
}
	if(flag==true){
		System.out.println("Automorphic");
}
	else{
		System.out.println("not Automorphic");
}
}
}
}