class square{
	public static void main(String[] args) {
		System.out.println("program starts");
		int num=3;
		char a='A';
		for(int i=1;i<=num;i++){
			for(int j=1;j<=num;j++){
				System.out.print(a);
				++a;
			}
			System.out.println("");
		}
		System.out.println("program ends..");
	}
}