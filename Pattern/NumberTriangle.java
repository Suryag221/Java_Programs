class NumberTriangle{
	public static void main(String[] args) {
		int n = 5;
		for (int row=1; row<=n ;row++) {
			int a = 1;
			for (int col=1; col<=(n*2)-1 ;col++ ) {
				if(row+col>=n+1 && col-row<=n-1){
					if(col<n){
					System.out.print(a);
					a++;
					}
					else
					{
					System.out.print(a);
					a--;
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