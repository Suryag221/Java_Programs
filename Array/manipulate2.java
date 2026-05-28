class manipulate2{
	public static void manipulate(int[] nums) {
		int temp=nums[0];
		 nums[0]=nums[nums.length-1];
		 nums[nums.length-1]=temp;
		 printarray(nums);
	}
	public static void printarray(int[] nums) {
		for(int index=0;index<=nums.length-1;index++){
			System.out.print(nums[index]+" ");
		}
		System.out.println();
		
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		int[]a1={10,20,30,40,50};
		manipulate(a1);
		System.out.println("program ends..");
	}
}