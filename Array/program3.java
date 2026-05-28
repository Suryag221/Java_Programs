class program3{
	public static int test(int[] nums){
		int product=0;
		int last=nums.length-1;
		if(nums[last]%5==0){
			product=5;
		}
		else{
			product=nums[0]*nums[last];
		}
		return product;
	}
	public static void main(String[] args) {
		int[] a1={1,2,3,4,5};
		int result=test(a1);
		System.out.println(result);
		int[] a2={1,2,3,4,5,6};
		result=test(a2);
		System.out.println(result);
	}
}