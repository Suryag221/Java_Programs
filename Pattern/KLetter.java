class KLetter{
	public static void main(String[] args) {
		int n=17;
		for(int row=1;row<=n;row++){
			for(int col=1;col<=n;col++){
				if(col==(n%2) || row+col==n || row-1==col ){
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