class Demo{
	int z1=933;
	public void test(int a){
		float z1=94.34f;
		System.out.println("z1:" + z1);
		System.out.println("this:" + this);
		System.out.println("this.z1 :" + this.z1);
	}
}
class ThisKeyword{
	public static void main(String[] args) {
		System.out.println("Program starts..");
		Demo v1=new Demo();
		v1.test(5);
		System.out.println("v1 :" + v1);
		Demo v2=new Demo();
		System.out.println("v2 :" + v2);
		System.out.println("Program ends..");
	}
}