class Example{
	public static void main(String[] args) {
		String s1 = "java";
		String s2 = new String("Java");
		String s4 = new String("Java");
		String s3 = "Java";
		System.out.println(s1.hashCode()==s2.hashCode());
		System.out.println(s1.hashCode()==s3.hashCode());
		System.out.println(s2.hashCode()==s3.hashCode());
		System.out.println(s2.hashCode()==s4.hashCode());
		System.out.println(s2==s3);
                              
		System.out.println(" s1 : " + s1.hashCode());
		System.out.println(" s2 : " + s2.hashCode());
		System.out.println(" s3 : " + s3.hashCode());
		System.out.println(" s4 : " + s4.hashCode());

		System.out.println(s1.toString());
		System.out.println(s2.toString());
	}
}