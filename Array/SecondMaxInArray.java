class SecondMaxInArray{
	public static void main(String[] args) {
		int[] nums = {2, 10,-1, 4, 7, 15, 20, 5};
		int max1 = Integer.MIN_VALUE;
		int max2 = Integer.MIN_VALUE;
		for (int i =0; i<nums.length ; i++ ) {
			if(nums[i]>max1) 
				{
					max2 = max1;
					max1 = nums[i];
				}
			else if(max2<nums[i]) {
				max2 = nums[i];
			}
		}
		System.out.println(max1);
		System.out.println(max2);
		}
}