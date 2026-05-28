class LinearSearch{
	public static void test(int[] a1,int a ) {
		boolean flag=false;
		for(int i=0;i<= a1.length-1;i++){
			if(a1[i]==a){
				flag=true;
				break;
			}
		}
		if(flag==true)
		System.out.println("found");
	else
		System.out.println("not found");
	

		
	}
	public static void main(String[] args) {
		System.out.println("program starts");
		int[]a1= {10,20,30,40,50,60};
		test(a1,20);
		System.out.println("program ends");
	}
}