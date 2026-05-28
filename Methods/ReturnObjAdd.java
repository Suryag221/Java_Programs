class Demo{
	int Z1 = 293;
	public void count(){
		System.out.println("This is count()");
	}
}
class Sample extends Demo{
	double Z2 = 82.4;
	public void test(){
		System.out.println("This is test()");
	}
}
class ReturnObjAdd{
	public static Demo GetTheObject(String ClassName){
		if(ClassName.equals("Demo")){
			return new Demo();
		}
		else{
			return new Sample();
		}
	}
	
	public static void main(String[] args){
		System.out.println("Program starts");

		Demo D1 = GetTheObject("Demo");
		System.out.println("D1 :" + D1);

		System.out.println();
		Demo D2 = GetTheObject("Sample");
		System.out.println("D2 :" + D2);
		D2.count();



		System.out.println("Program ends");
	}

}

	