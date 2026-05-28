class Reverse{
	public static void main(String[] args) {
		String s1 = "Surya";
		String s2 = reverse(s1);
		System.out.println(s2);
	}
	public static String reverse(String s1){
		char[] ch = s1.toCharArray();
		int st =0;
		int end = ch.length-1;
		while(st<end){
			int temp = ch[st];
			ch[st] = ch[end];
			ch[end] = (char)temp;
			st++;
			end--;
		}
		String s2 = new String(ch);
		return s2;
	}
}