class manipulate3{
	public static void manipulate(int[] nums) {
		
		int last=nums.length-1;
		int mid=(nums.length-1)/2;
		if(nums[0]%3==0){
			nums[0]=3;
			printarray(nums);
		}
		
		if((nums[0]+nums[last])%4==0){
			nums[mid]=0;
			printarray(nums);	
		}
	}
	public static void printarray(int[] nums) {
		for(int index=0;index<=nums.length-1;index++){
			System.out.print(nums[index]+"");
		}
		System.out.println();
		
	}
	public static void main(String[] args) {
		System.out.println("program starts..");
		int[]a1={10,20,30,40,50};
		manipulate(a1);
		int[]a2={12,30,14,13};
		manipulate(a2);
		System.out.println("program ends..");
	}
}