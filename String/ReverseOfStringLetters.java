class ReverseOfStringLetters{
	public static void main(String[] args) {
		String s = "java is an oop lang";
		convert(s);
	}
	public static void convert(String s){
		int i = 0;
		String rev = "";
		while(i<s.length()){
			while(i<s.length() && s.charAt(i)==' '){
				rev += " ";
				i++;
			}
			int k = i;
			while(i<s.length() && s.charAt(i)!=' '){
				i++;
			}
			for(int j = i-1; j>=k; j--){
				rev += s.charAt(j);
			}
		}
		System.out.println(rev);
	}
}