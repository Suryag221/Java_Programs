class NumberTriangle32123{
	public static void main(String[] args) {
		int n = 3;
		for (int row=1; row<=(n*2)-1 ;row++) {
			int a = 3;
			for (int col=1; col<=(n*2)-1 ;col++ ) {
				if(row+col>=n+1 && col-row<=n-1 && row-col<=n-1 && row+col<=(n*3)-1){
					if(col<n) System.out.print(a);
					else System.out.print(a);
				}
				else{
					System.out.print(" ");
				}
			}	
			System.out.println();
		}
		}	
}