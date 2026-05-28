class Demo{
	public Demo(){
		System.out.println("This is the Demo() of Demo class");
	}
	public Demo(int a){
		System.out.println("This is the parameter constructor()");
	}
}
class ConstructorOverloading{
	public static void main(String[] args) {
		System.out.println("Program starts..");
		Demo C1=new Demo();

		System.out.println("Program ends..");
	}
}