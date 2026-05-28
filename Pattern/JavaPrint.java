class JavaPrint{
	public static void main(String[] args) {
		int n =9;
		for(int row = 1; row<=n; row++){
			for(int col =1; col<=n; col++){
				if(row==1 || row==n && col<=(n/2)+1 || col==(n/2)+1) System.out.print("* ");
				else System.out.print("  ");
			}
			System.out.print("  ");
			for (int col=1; col<=n ; col++ ) {
				if(row==1 || row==(n+1)/2 || col==1 || col==n) System.out.print("* ");
				else System.out.print("  ");
			}
			System.out.print("  ");
			for(int col=1; col<=n; col++){
				if((col==1 && row<(n/2)+1) || (col==n && row<(n/2+1)) || row-col==n/2 || row+col==(n*2)-(n/2)) System.out.print("* ");
				else System.out.print("  ");
			}
			System.out.print("  ");
			for (int col=1; col<=n ; col++ ) {
				if(row==1 || row==(n+1)/2 || col==1 || col==n) System.out.print("* ");
				else System.out.print("  ");
			}
			System.out.println();
		}
	}
}