class NumberDiamond32123{
	public static void main(String[] args) {
		int n = 7;
		for (int row=1; row<=(n*2)-1 ;row++) {
			int a = n;
				for (int col=1; col<=(n*2)-1 ;col++ ) {
					if(row+col>=n+1 && col-row<=n-1 && row-col<=n-1 && row+col<=(n*3)-1) 
						System.out.print(a + " ");
					else 
						System.out.print("  ");
					if(col<n) a--;
					else a++;
				}	
				System.out.println();
		}	
	}	
}