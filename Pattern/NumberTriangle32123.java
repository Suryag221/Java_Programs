class NumberTriangle32123{
	public static void main(String[] args) {
		int n = 3;
		for (int row=1; row<=n ;row++) {
			int a = row;
			for (int col=1; col<=(n*2)-1 ;col++ ) {
				if(row+col>=n+1 && col-row<=n-1){
					if(col<n) System.out.print(a--);
					else System.out.print(a++);
				}
				else{
					System.out.print(" ");
				}
			}	
			System.out.println();
		}
		}	
}