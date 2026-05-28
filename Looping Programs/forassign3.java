class forassign3{
	public static void test(int num){
		for(int count=1;count<=num;count++){
			if(count%2==0){
				System.out.println(count);
			}
		}
	}
	public static void main(String[] args) {
		test(5);
		test(10);
	}



	
}