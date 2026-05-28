class MinInArray{
	public static void main(String[] args) {
		int[] nums = {2, 10,1, 4, 7, 20, 5};
		int min = 0;
		for (int i =1; i<nums.length ; i++ ) {
			if(min>nums[i]) min= nums[i];
		}
		System.out.println(min);
		}
}