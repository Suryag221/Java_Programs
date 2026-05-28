class program4{
	public static boolean test(int[] nums) {
		boolean result=false;
		if(nums[0]==nums[nums.length-3]&&nums[1]==nums[nums.length-2]&&nums[2]==nums[nums.length-1]){
			result=true;
		}
		return result;

		
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		int[]a1={10,20,30,40,50,60};
		boolean result=test(a1);
		System.out.println(result);

		int[]a2={20,30,40,50,20,30,40};
		result=test(a2);
		System.out.println(result);
		System.out.println("program ends..");
	}
}