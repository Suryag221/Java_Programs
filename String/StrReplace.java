class StrReplace{
	public static String test(String str){
		String result=null;
		char[]c1= str.toCharArray();
		int last= c1.length-1;
		int middle= (c1.length-1)/2;

		if(c1[middle]!=c1[0]){
			c1[0]='x';
		}
		if(c1[last]==c1[middle]){
			c1[last]=c1[middle];
		}
		result=String.valueOf(c1);
		return result;
	}
	public static void main(String[] args) {
		System.out.println("program start");
		String result=test("javaclass");
		System.out.println(result);
		String res = test("classjava");
		System.out.println(res);
		System.out.println("program ends");
	}
}