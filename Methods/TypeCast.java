class TypeCast{
	public static void test(int a) {
		System.out.println("This is test(int a)");
		System.out.println("a :" + a);
	}
	public static void test(byte a){
		System.out.println("This is test(byte a)");
		System.out.println("a :" + a);
	}
	public static void main(String[] args) {
		System.out.println("Program starts..");
		int v1=20;
		test(v1);
		short v2=30;
		test((byte)v2);
		System.out.println("Program ends..");
	}
}