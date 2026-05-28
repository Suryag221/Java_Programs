class Number100111{
		public static void main(String[] args) {
		int n=5;
		for(int row=1;row<=n;row++){
			for(int col=1;col<=n;col++){ 
				if (row>=col) {
					if(row%2==0){
						System.out.print(0);

					}
					else {
						System.out.print(1);
					}
				}
			else
			{
				System.out.print(" ");	
			}
		}
			System.out.println();
			}
	}
	}