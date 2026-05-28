class program5{
	public static int test(int[] nums) {
		int result=0;
		int mid=(nums.length-1)/2;
		int last=nums.length-1;
		int dif=nums[0]-nums[last];
		
		if(nums[mid]%2==0){
			result=nums[mid];
		}
		else{
			result=dif;
		}
		return result;
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		int[]a1={4,2,3,5};
		int result=test(a1);
		System.out.println(result);

		System.out.println("program ends..");
	}
}