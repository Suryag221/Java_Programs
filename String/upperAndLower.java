class upperAndLower{
	public static void main(String[] args) {
		String s1 = "progRAMMing";
		convert(s1);
	}
	public static void convert(String s){
		String s2 = "";
		for (int i=0; i<s.length() ; i++ ) {
			char ch = s.charAt(i);
			// if(i%2==0 && ch>='a' && ch<='z'){
			// 	ch = (char)(ch-32);	
			// }
			// if(i%2!=0 && ch>='A' && ch<='Z'){
			// 	ch = (char)(ch + 32);
			// }
			// s2 += ch;

			if(i%2==0){
				if(ch>='a' && ch<='z'){
					ch = (char)(ch-32);	
				}
				// s2+= ch;
			}
			else{
				if(ch>='A' && ch<='Z'){
					ch = (char)(ch+32);	
				}
				
			}
			s2+= ch;
		}
		System.out.println(s2);
	}
}
