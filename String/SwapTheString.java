class SwapTheString{
	public static void main(String[] args) {
		String s1 = "java";
		char[] s1ch = s1.toCharArray();
		String s2 = "world";
		char[] s2ch = s2.toCharArray();
		int length = s1.length()>s2.length()?s1.length():s2.length();
		for(int i=0; i<length; i++){
			if()
			s1ch[i] = (char)(s1.charAt(i) + s2.charAt(i));
			s2ch[i] = (char)(s1.charAt(i) - s2.charAt(i));
			s1ch[i] = (char)(s1.charAt(i) - s2.charAt(i));
		}
		System.out.println(s1ch);
		System.out.println(s2ch);
	}
}