class NumberTriangleReverse{
	public static void main(String[] args) {
		int n = 3;
		int a = 1;
		for (int row=1; row<=n ;row++) {
			for (int col=1; col<=(n*2)-1 ;col++ ) {
				if(row+col>=n+1 && col-row<=n-1){
					if(col==(n+1)/2){
					System.out.print(a);
					}
					else if(col<n){
					System.out.print(++a);
					}
					else
					{
					System.out.print(--a);
					}
				}
				else{
					System.out.print(" ");
				}
				
			}	
			System.out.println();
		}
		}	
}