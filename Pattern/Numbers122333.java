class Numbers122333{
		public static void main(String[] args) {
		int n=5;
		for(int row=1;row<=n;row++){
			int a =1    ;
			for(int col=1;col<=n;col++){ 
				if(row+col>=n+1){
					System.out.print(a++);

				}
				else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
	}
	}