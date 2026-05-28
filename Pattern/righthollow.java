class righthollow{
	public static void main(String[] args) {
		System.out.println("program starts..");
		int n=5;
		for(int row=1;row<=n;row++){
			for(int col=1;col<=n;col++){
				if(row==col||row==n||col==1)
					System.out.print(" * ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
	}
}