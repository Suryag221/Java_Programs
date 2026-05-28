class QLetter{
	public static void main(String[] args) {
		int n=9;
		for(int row=1;row<=n;row++){
			for(int col=1;col<=n;col++){
				if(row==1 || row==n-1 || (col==1 && row<n) || (col==n && row<n) || (row==col && row+col>=n+1)){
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