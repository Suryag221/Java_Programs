class AlphabetPattern{
	public static void main(String[] args) {
		int n=10;
		char alp = 'A';
		for(int row=1;row<=n;row++){
			for(int col=1;col<=n;col++){
				System.out.print(alp);
			}
			alp++;
			System.out.println();
		}
	}
}