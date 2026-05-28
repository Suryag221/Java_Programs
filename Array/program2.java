class program2{
	public static boolean test(int[] nums) {
		boolean result=false;
		int last=nums.length-1;
		int mid=(nums.length-1)/2;
		int sum=nums[0] +nums[last];
		if(sum==nums[mid]){
			result=true;
		}
		return result;
		
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		int[] a1={10,20,60,40,50};
		boolean result=test(a1);
		System.out.println(result)	;
		int[] a2={10,20,30};
		  result=test(a2);
		System.out.println(result);

		System.out.println("program ends..");
	}
}