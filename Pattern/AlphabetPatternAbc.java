class AlphabetPatternAbc{
	public static void main(String[] args) {
		int n=3;
		for(int row=1;row<=n;row++){
			char alp = 'A';
			for(int col=1;col<=n;col++){
				System.out.print(alp);
				alp++;
			}
			System.out.println();
		}
	}
}