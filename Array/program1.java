class program1{
	public static int test( int[] nums) {
		int sum=0;
		int last=(nums.length-1);
		int mid=(nums.length-1)/2;
		sum=nums[0]+nums[mid]+nums[last];
		return sum;

		
	}
	public static void main(String[] args) {
		System.out.println("program starts");
		int[] a1={10,20,30,40,50};
		int sum=test(a1);
		System.out.println(sum);

		int[]a2={10,20,30};
		sum=test(a2);
		System.out.println(sum);
		System.out.println("program ends");
	}
}