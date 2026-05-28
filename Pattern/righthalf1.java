class righthalf1{
		public static void main(String[] args) {
		System.out.println("program starts..");
		int n=6;
		for(int row=1; row<=n; row++){
			for(int col=1; col<=n;col++){
				if(row>=col){
					System.out.print(row);
				}
				else
					System.out.print(" ");
				
			}
			System.out.println();
		}
	}
}
