class Demo{
	int v1=10;
	public void test(){
		System.out.println("This is test() of Demo");
		System.out.println(v1);
	}
}
class ObjectCreate{
	public static void main(String[] args) {
		System.out.println("Program starts");
		Demo d1=new Demo();
		Demo d2=new Demo();
		Demo d3=d1;
		System.out.println("d1:" + d1);
		System.out.println("d2:" + d2);
		System.out.println("d3:" + d3);
		System.out.println("d1.v1:" + d1.v1);
		d1.v1=20;
		System.out.println("d1.v1 =" + d1.v1);
		System.out.println("d2.v1 =" + d2.v1 );
		d3.v1=-5;
		System.out.println("d1.v1:" + d1.v1);
		System.out.println("Program ends");
	}
}