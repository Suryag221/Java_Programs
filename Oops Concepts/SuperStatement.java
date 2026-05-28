class Demo{
	public Demo(int a){
		System.out.println("This is constructor of Demo/Super class");
	}
}
class Sample extends Demo{
	public Sample(){
		super(10);
		System.out.println("This is Constructor of Sample/ Sub class");
	}
}
class SuperStatement{
	public static void main(String[] args) {
		Sample S1 = new Sample();
	}
}