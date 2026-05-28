class Triangle{
	public static void main(String[] args) {
		int n=7;
		for (int row = 1; row<=n ; row++ ) {
			for(int col = 1; col<n*2; col++) {
				// i

					if(row+col<=n+1 ||
					 col-row>=n-1){
					System.out.print("*");
				}
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}