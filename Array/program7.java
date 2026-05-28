class program7{
	public static void test(int[] nums) {
		int last=nums.length-1;
		for(int index=0;index<=last;index++){
			System.out.print(nums[index]);
		}
		nums[0]=0;
		nums[last]=0;
		System.out.println();

		for(int index=0;index<=last;index++){
			System.out.print(nums[index]);
		}
		System.out.println();
		
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		int[] a1={10,20,30,40,50};
		test(a1);

		System.out.println("program ends..");
	}
}