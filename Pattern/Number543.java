class Number543{
		public static void main(String[] args) {
		int n=5;
		for(int row=1;row<=n;row++){
			int a =5;
			for(int col=1;col<=n;col++){ 
				if(row>=col){
					System.out.print(a--);

				}
				else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
	}
	}