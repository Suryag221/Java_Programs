class CharPalindrome{
	public static void main(String[] args) {
		char[]ch={'m','a','d','a','m'};
		System.out.println(FindChar(ch));

	}
	public static String FindChar(char[]ch){
		int st=0;
		int last=ch.length-1;
		while(st<last){
			if(ch[st]==ch[last]){
			st++;
			last--;
			}
			else{
				return "Not Palindrome";
			}
			
		}
		return " palindrome";	
	}

	}