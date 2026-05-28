class CountOfChar{
	public static void main(String[] args) {
		String str = "HeLlo";
		str = str.toUpperCase();
		System.out.println(str);
		char ch = 'L';
		if(ch>='a'&& ch<='z'){
			ch = (char)(ch-32);
		}
		int count = 0;
		for (int i=0;i<str.length() ; i++) {
			char check = str.charAt(i);
			if(ch==check) count++;
		}
		System.out.println(count);
	}
}