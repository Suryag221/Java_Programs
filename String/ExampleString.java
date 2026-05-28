class ExampleString{
	public static void main(String[] args) {
		String s1 = "I love java";
		String[] str = s1.split("\\s+");
		String s2 = "";
		for (int i=0;i<str.length ;i++ ) {
			String s3 = str[i];
			char[] ch = s3.toCharArray();
			if(ch[0] >= 'a' && ch[0] <='z'){
				ch[0] = (char) (ch[0] - 32);
				System.out.println(ch);
			}
			
		}
	}
}