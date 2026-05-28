class AlphabetAndNoPattern{
	public static void main(String[] args) {
		int n=3;
		for(int row=1;row<=n;row++){
			char alp = 'A';
			for(int col=1;col<=n;col++){
				if(row==col){
					System.out.print(alp);
				}
				else{
					System.out.print(row+col);
				}
				alp++;
			}
			System.out.println();
		}
	}
}