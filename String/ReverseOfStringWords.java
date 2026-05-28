class ReverseOfStringWords{
	public static void main(String[] args) {
		String s = "java is an oop lang";
		convert(s);
	}
	public static void convert(String s){
		int i = s.length()-1;
		String rev = "";
		while(i>=0){
			while(i>=0 && s.charAt(i)==' '){
				rev += " ";
				i--;
			}
			int k = i;
			while(i>=0 && s.charAt(i)!=' '){
				i--;
			}
			for(int j = i+1; j<=k; j++){
				rev += s.charAt(j);
			}
		}
		System.out.println(rev);
	}
}