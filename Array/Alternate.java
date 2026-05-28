class Alternate{
	public static void printarray(int[] nums){
		for(int i=0;i<=nums.length-1;i++){
			System.out.print(nums[i] + " ");
		}
		System.out.println();
	}

	public static int[] test(int[] a,int[] b){
		int[] c = new int[a.length+b.length];
		int j=0;
		for(int i=0;i<=a.length-1;i++){
			c[j]=a[i];
			j=j+2;
		}
		j=1;
		for(int i=0;i<=b.length-1;i++){
			c[j]=b[i];
			j=j+2;
		}
		return c;
	}

	public static void main(String[] args){
		System.out.println("program starts..");
		int[] a = {10,20,30,40,50};
		printarray(a);
		int[] b = {1,2,3,4,5};
		printarray(b);
		int[] c = test(a,b);
		printarray(c);
		System.out.println("program ends..");
	}
}