class ArrayPalindrome{
	public static void main(String[] args) {
		int[]a={121,542,151};
		for(int i=0;i<a.length;i++){
			System.out.println(FindPal(a[i]));
		}
	}
	public static String FindPal(int a){
		int temp=a;
		int rev=0;
		while(a>0){
			int rem=a%10;
			rev=(rev*10)+rem;
			a/=10;
		}
		if(temp==rev){
			return "palindrome";
		}
		else{
			return "Not palindrome";
		}
		
	}
}