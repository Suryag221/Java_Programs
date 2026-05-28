class SecondMinInArray{
	public static void main(String[] args) {
		int[] nums = {2, 10,-1, 4, 7, 15, 20, 5};
		int min = Integer.MAX_VALUE;
		int secMin = Integer.MAX_VALUE;
		for (int i =0; i<nums.length ; i++ ) {
			if(min>nums[i]) 
				{
					secMin = min;
					min = nums[i];
				}
			else if(secMin>nums[i]) {
				secMin = nums[i];
			}
		}
		System.out.println(min);
		System.out.println(secMin);
		}
	}