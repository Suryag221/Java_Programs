class arraycreation1{
	public static void printarray(int[] nums){
		for(int i=0;i<=nums.length-1;i++){
			System.out.print(nums[i]);
		}
		System.out.println();
	}
	public static int[] test(int[] nums) {
		int[]a1=new int[nums.length];
		int j=0;
		for(int i=nums.length-1;i>=0;i--){
			a1[i]=nums[j];
			j++;
		}
		return a1;
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		int[]a1={10,20,30,40};
		printarray(a1);
		int[]res=test(a1);
		printarray(res);
		System.out.println("program ends..");
	}
}