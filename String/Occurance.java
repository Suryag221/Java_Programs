class Occurance{
	public static void main(String[] args) {
		String s = "banana";
		Occur(s);
	}
	public static void Occur(String s){
		char[] ch = s.toCharArray();
		for(int i=0; i<ch.length-1; i++){
			int count=1;
			for(int j=i+1; j<ch.length; j++){
				if(ch[i]==ch[j]){
					count++;
					ch[j] = ' ';
				}
			}
			if(ch[i]!=' ')
			System.out.println(ch[i] + " ==> " + count);
		}
	}
}