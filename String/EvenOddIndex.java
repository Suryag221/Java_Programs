class EvenOddIndex{
	public static void main(String[] args) {
		String s1 ="proGraMMiNg";

		System.out.println(FindEvenOdd(s1));
	}
	public static String FindEvenOdd(String s1){
		String s2 = "";

		for(int i = 0; i<s1.length();i++){
			char ch = s1.charAt(i);
			if(i%2==0){
				if(ch>='a' && ch<='z')
				ch = (char) (ch-32);
			}
			else{
			if(ch>='A' && ch<='Z')
				ch = (char) (ch+32);
		}
			s2+=ch;

		}
		return s2;
	}
}