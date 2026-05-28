interface Demo{
	int a1 = 12;
}
class Sample implements Demo{
	double k1 = 63.3;
	public void test(){
		System.out.println("This is the test()");
	}
}
class InterfaceUpCast{
	public static void main(String[] args) {
		System.out.println("Program starts");
		Demo D1 = new Sample();
		System.out.println("D1.a1 :" + D1.a1);
		System.out.println("Program ends");
	}
}