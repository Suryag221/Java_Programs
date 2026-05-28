class Demo{
	public Demo(){
		System.out.println("This is the constructor() of Demo class");
	}
	public static void test(int a){
		System.out.println("This is the test() of Demo class");
	}
}
class Constructor1{
	public static void main(String[] args) {
		System.out.println("Program starts..");
		Demo.test(5);
		new Demo();
		System.out.println("Program ends..");
	}
}