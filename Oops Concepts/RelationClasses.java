class Demo{
	int Z1=244;
	Sample ref1 = new Sample();
	public void test(){
		System.out.println("This is the test() of Demo class");
	}

}
class Sample{
	int a1=213;
	public void view(){
		System.out.println("This is view() of sample class");
	}
}



class RelationClasses{
	public static void main(String[] args) {
		System.out.println("Program starts..");
		Demo R1 = new Demo();
		System.out.println(R1.ref1.a1);
		R1.test();
		R1.ref1.view();
		System.out.println(R1.Z1);
		System.out.println("Program ends..");
	}
}