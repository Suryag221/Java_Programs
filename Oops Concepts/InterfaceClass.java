interface Run{
	int a1=234;
	abstract public void test();
}
interface Sample extends Run{
	abstract public void count();
}
class Demo implements Sample{
	@Override
	public void test(){
		System.out.println("This is test() of Run-Interface");
	}
	public void count(){
		System.out.println("This is count() of Sample-Interface");
	}
}
class InterfaceClass{
	public static void main(String[] args) {
		System.out.println("Program starts..");
		System.out.println(Run.a1);
		Demo d1 = new Demo();
		d1.test();
		d1.count();

		System.out.println("Program ends..");
	}
}