class forassign4{
	public static void odd(int num) {
		for(int count=1;count<=num;count++){
			if(count%2!=0){
				System.out.println(count+"is odd number");
			}
		}
	}
	public static void main(String[] args) {
		odd(5);
		odd(10);
	}
}