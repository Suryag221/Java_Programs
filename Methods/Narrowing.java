class Narrowing{
	public static void main(String[] args) {
		System.out.println("Program starts");
		char c1 = 'M';
		System.out.println("c1 :" + c1);
		byte b1 = (byte)c1;
		System.out.println("b1 :"+ b1);
		short s1 = (short) c1;
		System.out.println("s1:"+ s1);

		System.out.println("Program ends");
	}
}