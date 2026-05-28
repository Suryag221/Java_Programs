class ReverseSentence{
	public static void main(String[] args) {
		String s1 = "java is an oop lang";
		System.out.println(FindSentence(s1));
	}
	public static String FindSentence(String s1){
		String rev = " ";
		String[] str = s1.split("\\s+");
		for(int i=str.length-1 ;i>=0;i--){
			rev+=str[i];
		
		rev+=" ";
	}
		return rev.trim();
		}
		
	}