class ReplaceChar{
	public static String test(String str){
		String result=null;
		char[]c1=str.toCharArray();
		c1[0]='a';
		int last=c1.length-1;
		c1[last]='a';
		result= String.valueOf(c1);
		return result;
	}
	public static void main(String[]args){
		System.out.println("program starts");
		String result = test("javaclass");
		System.out.println(result);
		System.out.println("program ends");
	}
}