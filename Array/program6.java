class program6{
	public static boolean test(int [] nums){
		
		boolean result=false;
		int mid=(nums.length-1)/2;
		int last=nums.length-2;
		if(nums[mid]-nums[last]==nums[3]){
			result=true;
		}
		return result;
		
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		int[]a1={1,5,3,2};
		boolean result=test(a1);
		System.out.println(result);
		System.out.println("program ends..");
	}
}