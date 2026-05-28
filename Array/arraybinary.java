class arraybinary{
	public static void printarray(int[] nums) {
		for(int index = 0;index <= nums.length-1; index++){

			System.out.print(nums[index]);
		}
		System.out.println();
	}

	public static int[] binary(int[] a1) {
		int[]c1=new int[a1.length];
		for(int i=0;i<=a1.length-1;i++){
			c1[i]=a1[i]%2;
		}
		return c1;
		
	}

	public static void main(String[] args) {
		System.out.println("program starts..");
		int[]c1={1,2,3,4,5};
		int[]res=binary(c1);
		printarray(res);
		System.out.println("program ends..");
	}
}