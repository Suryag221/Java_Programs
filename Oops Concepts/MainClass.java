class sample{
	static double z1=6327.737;
	public static void view(){
		System.out.println("This is view() of sample");
	}
}

class MainClass{
	static int v1=10;
	public static void test() {
		System.out.println("This is test() of MainClass");
		int sum=20+v1;
		System.out.println(sum);
		
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		int result;
		result=20+v1;
		System.out.println(result);
		test();
		System.out.println(sample.z1);
		sample.view();
		System.out.println("program ends..");
	}
}