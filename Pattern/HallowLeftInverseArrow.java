class HallowLeftInverseArrow{
	public static void main(String[] args) {
		int n=7;
		for (int row = 1; row<=n*2-1 ; row++ ) {
			for(int col = 1; col<=n; col++) {
					if(row+col==n+1 ||row-col==n-1||col==1||row==n*2-1||row==1){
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