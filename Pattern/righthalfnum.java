class righthalfnum{
	public static void main(String[] args) {
		System.out.println("program starts..");
		int n=6;
		char a='A';
		for(int row=1; row<=n; row++){
			for(int col=1; col<=n;col++){
				if(row>=col){
					System.out.print(a++);
					
				}
				else
					System.out.print(" ");
				
			}
			System.out.println();
		}
	}
}