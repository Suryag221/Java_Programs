class Demo{
	int A1 = 672;
	public void test(){
		System.out.println("This is test()");
	}
}
class Sample extends Demo{
	double z1 = 73.23;
	public void view(){
		System.out.println("This is view()");
	}
}
class UpCastDownCast{
	public static void main(String[] args) {
		System.out.println("Program starts");
		Demo D1 = new Demo();
		D1.test();
		Sample S1 = new Sample();
		S1.view();
		S1.test();

		System.out.println();

		Demo ref1 = new Sample(); // UpTypeCasting
		Demo ref2 = S1;//  UpTypeCasting
		ref1.test();
		ref2.test();

		System.out.println();
		
		Sample S2 = (Sample) ref1; // DownTypeCasting
		Sample S3 = (Sample) ref2; // DownTypeCasting
		S2.test();
		S2.view(); 
		S3.test();
		S3.view();

		System.out.println("Program ends");
	}
}