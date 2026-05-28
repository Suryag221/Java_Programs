class MaximumSumOfEachColumn {
	public static void main(String[] args) {
		int[][] arr ={{1,2,3},{4,5,6},{7,8,9},{10,11,12}};
		checkMax(arr);
	}
	public static void checkMax(int[][] arr){
		for(int i=0; i<arr[0].length;i++){
			int max = Integer.MIN_VALUE;
			for(int j=0; j<arr.length;j++){
				if(max<arr[j][i]){
					max=arr[j][i];
				}
			}				
			System.out.println(max);
		}
	}
}