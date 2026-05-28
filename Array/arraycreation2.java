class arraycreation2{
	public static void printarray(int[] nums) {
		for(int i=0;i<=nums.length-1;i++){
			System.out.print(nums[i]);
		}
		System.out.println();
	}
	public static int[] test(int[] a1,int[] b1) {
		int[]c1=new int[a1.length+b1.length];
		int j=0;
		for(int i=0;i<=a1.length-1;i++){
			c1[j]=a1[i];
			j++;
		}
		for(int k=0;k<=b1.length-1;k++){
			c1[j]=b1[k];
			j++;
		}
		return c1;
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		int[]c1={10,20,30};
		int[]c2={100,200};
		int[]res=test(c1,c2);
		printarray(res);
		System.out.println("program ends..");
	}
}