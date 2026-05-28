class Demo{
	int a1 = 2344;
	public void test(){
		System.out.println("This is test() of Demo class");
	}
}
class Sample1 extends Demo{
	double z1 = 23.34;
	public void view(){
		System.out.println("This is view() of Sample1 class");
	}
}
class Run1 extends Demo{
	String str = "Java";
	public void count(){
		System.out.println("This is count() of Count class");
	}
}
class Sample2 extends Sample{
	double z2 = 343.3;
	public void view2(){
		System.out.println("This is view2 of Simple2 class");
	}
}
class Sample3 extends Sample{
	double z3 = 34.34;
	public void view3(){
		System.out.println("This is view3 of Simple3 class");
	}
}
class Run2 extends Run{
	String string = "core";
	public void count1(){
		System.out.println("This is count1 of Run1 class");
	}
}
class HybridInheritance{
	public static void main(String[] args) {

		System.out.println("Program starts..");

		Demo D1 = new Demo();
		Sample1 S1 = new Sample1();
		Run1 R1 = new Run1();
		Sample2 S2 = new Sample2();
		Sample3 S3 = new Sample3();
		Run2 R2 = new Run2();

		System.out.println("D1.a1 :" + D1.a1);
		D1.test();
		System.out.println("S1.z1 :" + S1.z1);
		S1.view();
		System.out.println("S1.a1 :" + S1.a1);
		S1.test();
		System.out.println("R1.str :" + R1.str);
		R1.count();
		System.out.println("R1.a1 :" + R1.a1);
		R1.test();
		System.out.println("S2.z2 :" + S2.z2);
		S2.view2();
		System.out.println("S2.z1 :" + S2.z1);
		S2.view();
		System.out.println("S3.z3 :" + S3.z3);
		S3.view3();
		System.out.println("S3.z1 :" + S3.z1);
		S3.view();
		System.out.println("R2.string :" + R2.string);
		R2.count1();
		System.out.println("R2.str :" + R2.str);
		R2.count();


		System.out.println("Program ends..");
	}
}