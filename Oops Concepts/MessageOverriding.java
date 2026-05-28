class MessageV1{
	public void delivered(){
		System.out.println("This shows time");

	}
}
class MessageV2 extends MessageV1{
	@Override
	public void delivered(){
		System.out.println("This shows 2 black ticks ");
	}
}
class Messagev3 extends MessageV1{
	@Override
	public void delivered(){
		System.out.println("This shows 2 blue ticks");
	}
}
class MessageOverriding{
	public static void main(String[] args) {
		System.out.println("Program starts");
		MessageV1 V1 = new MessageV1();
		V1.delivered();
		MessageV2 V2 = new MessageV2();
		V2.delivered();
		Messagev3 V3 = new Messagev3();
		V3.delivered();
	}
}