class Palindrome{
public static void main(String [] args){
int value = 121;
int rev = 0;
int temp = value;
while(value>0){
	int rem = value%10;
	rev = (rev * 10)+rem;
	value/=10;
	
}
	if(rev == temp){
		System.out.println("Palindrome");
}
	else{
		System.out.println("not Palindrom");
}
}
}