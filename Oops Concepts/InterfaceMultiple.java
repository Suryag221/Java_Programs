interface Run1{
	public void view();
}
interface Run2{
	public void count();
}
class Demo implements Run1,Run2{
	@Override
	public void view(){
		System.out.println("This is view() of Run1-Interface");
	}
	@Override
	public void count(){
		System.out.println("This is count() of Run2-Interface");
	}
}
class InterfaceMultiple{
	public static void main(String[] args) {
		System.out.println("Program starts..");
		Demo d1 = new Demo();
		d1.view();
		d1.count();

		System.out.println("Program ends..");
	}
}