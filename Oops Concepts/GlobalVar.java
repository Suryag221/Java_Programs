class Sample{
	int z1;
	public void test(int a){
		double c1=2.5;
		System.out.println(z1);
		System.out.println(c1);
	}
	public void count(){
		System.out.println(z1);
	}
}

class GlobalVar{
	public static void main(String[] args) {
		System.out.println("Program start");
		Sample s1=new Sample();
		s1.test(5);
		System.out.println("Program ends");
	}
}