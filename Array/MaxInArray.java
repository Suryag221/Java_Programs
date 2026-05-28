class MaxInArray{
	public static void main(String[] args) {
		int[] nums = {2, 10,-1, 4, 7, 20, 5};
		int max = nums[0];
		for (int i =1; i<nums.length ; i++ ) {
			if(max<nums[i]) max= nums[i];
		}
		System.out.println(Integer.MIN_VALUE);
		System.out.println(Integer.MAX_VALUE);
		System.out.println(max);
		}
}