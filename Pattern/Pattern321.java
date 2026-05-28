class Pattern321{
	public static void main(String[] args) {
		int n=9;
		for (int i=1; i<=n; i++ ) {
			int count = 1;
			for (int j=1; j<=(n*2)-1 ; j++ ) {
				if(i+j>=n+1 && j-i<=n-1){
					if(count%2!=0)
						System.out.print(i);
					else
						System.out.print('-');
				count++;
				}
				else
					System.out.print(" ");
			}
			System.out.println();
		}
	}
}