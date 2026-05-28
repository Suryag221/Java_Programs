class MLetter{
	public static void main(String[] args) {
		int n=7;
		char Letter = 'M';
		for(int row=1;row<=n;row++){
			for(int col=1;col<=n;col++){
				if(col==1 || col==n || ((row==col) && (row<=(n+1)/2)) || ((row+col==n+1) && (row<=(n+1)/2)) ){
					System.out.print(Letter);
				}
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}