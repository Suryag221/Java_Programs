class StrWithout{
	public static String test(String str){
		String result=null;
		char[]c1=str.toCharArray();
		char[]c2=new char[c1.length-2];
		int j=1;
		for(int i=0;i<=c2.length-1;i++){
			c2[i]=c1[j];
			j++;
		}
		result=String.valueOf(c2);
		return result;
	}
	public static void main(String[] args) {
		System.out.println("program starts");
		String result=test("java");
		System.out.println(result);
		String res=test("ashoii");
		System.out.println(res);
		System.out.println("program ends");
	}
}