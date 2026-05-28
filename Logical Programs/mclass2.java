class demo{
	int v=10;
	public void test(){
		System.out.println("test of demo");
		System.out.println(v);
	}
}
class mclass2{
	int a=20;
	public void count(){
		System.out.println("count of mclass2");
		new demo().test();
		System.out.println(a);
	}
	public static void main(String[] args) {
		System.out.println("start");
		System.out.println(new demo().v);
		System.out.println(new mclass2().a);
		new mclass2().count();
		System.out.println("end");
	}
}