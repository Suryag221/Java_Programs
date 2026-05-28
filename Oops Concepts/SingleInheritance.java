class Demo{
	int a1=100;
	public void test(){
		System.out.println("This is test() of Demo class");
	}
}
class Sample extends Demo{
	double z1=63.63;
	public void view(){
		System.out.println("This is view() of sample class");
	}
}
class SingleInheritance{
	public static void main(String[] args) {
		System.out.println("Program starts..");
		Demo D1 = new Demo();
		System.out.println("D1.a1:" + D1.a1);
		D1.test();
		Sample S1 = new Sample();
		System.out.println("S1.z1:" + S1.z1);
		System.out.println("S1.a1:" + S1.a1);
		S1.view();
		S1.test();
		System.out.println("Program ends..");
	}
}