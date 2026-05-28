class Demo{
	int a1 = 1003;
	public void test(){
		System.out.println("This is test() of Demo class");
	}
}
class Sample extends Demo{
	double z1 = 63.37;
	public void view(){
		System.out.println("This is view() of Sample class");
	}
}
class Run extends Sample{
	String str = "Java";
	public void count(){
		System.out.println("This is count() of Run class");
	}
}
class MultiLevelInheritance{
	public static void main(String[] args) {
		System.out.println("program starts..");
		Demo D1 = new Demo();
		Sample S1 = new Sample();
		Run R1 = new Run();
		System.out.println("D1.a1 :" + D1.a1);
		D1.test();
		System.out.println("S1.z1 :" + S1.z1);
		S1.view();
		System.out.println("S1.a1 :" + S1.a1);
		S1.test();
		System.out.println("R1.str :" + R1.str);
		R1.count();
		System.out.println("R1.z1 :" + R1.z1);
		R1.view();
		System.out.println("R1.a1 :" + R1.a1);
		R1.test();
		System.out.println("Program ends..");
	}
}