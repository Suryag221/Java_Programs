class JavaPattern{
	public static void main(String[] args) {
		int n =11;
		for(int row = 1; row<=n; row++){
			for(int col =1; col<=n; col++){
				if(row==1 || row==n && col<=(n/2)+1 || col==(n/2)+1){
					System.out.print("* ");
				}
				else 
					System.out.print("  ");
			}
			System.out.println();
		}
		System.out.println();
		for (int i=1; i<=n ;i++ ) {
			for (int j=1; j<=n ; j++ ) {
				if(i==1 || i==(n+1)/2 || j==1 || j==n) System.out.print("* ");
				else System.out.print("  ");
			}
			System.out.println();
		}
		System.out.println();
		int num = (n/2)+1;
		for(int row = 1; row<=num; row++){
			for(int col =1; col<=num*2; col++){
				if(row==col || row+col==num*2){
					System.out.print("* ");
				}
				else 
					System.out.print("  ");
			}
			System.out.println();
		}
		System.out.println();
		for (int i=1; i<=n ;i++ ) {
			for (int j=1; j<=n ; j++ ) {
				if(i==1 || i==(n+1)/2 || j==1 || j==n) System.out.print("* ");
				else System.out.print("  ");
			}
			System.out.println();
		}
	}
}