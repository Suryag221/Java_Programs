class Demo{
	int v1=10;
	public void test(){
		System.out.println("This is test() of DemoClass");
		System.out.println(v1);
	}
}

class MainClass2{
	double z1=849.894;
	public void count(){
		System.out.println("This is count() of MainClass2");
		new Demo().test();
		System.out.println(z1);
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		new Demo().test();
		System.out.println(new Demo().v1);
		System.out.println(new MainClass2().z1);
		new MainClass2().count();
		System.out.println("program ends..");
	}
}