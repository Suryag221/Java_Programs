class arraycreation{
	public static void printarray(int[] nums) {
		for(int i=0;i<=nums.length-1;i++){
			System.out.print(nums[i] + " ");
		}
		System.out.println();
	}
	public static int[] test(int[] nums) {
		int[]a1=new int[nums.length-2];
		int j=1;
		for(int i=0;i<nums.length-2;i++){
			a1[i]=nums[j];
			j++;
		}
		return a1;
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		int[]nums={10,20,30,40};
		printarray(nums);
		int[]res=test(nums);
		printarray(res);
		System.out.println("program ends..");
	}
}