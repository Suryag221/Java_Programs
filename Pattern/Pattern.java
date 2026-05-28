class Pattern{
	public static void main(String[] args) {
		int  n = 3;
		print(n);
	}
	public static void print(int n){
		
		for(int i=1; i<=(n*2)-1; i++){
			int a = n;
			for(int j=1; j<=(n*2)-1; j++){
				if((i+j)>=(n+1) && (j-i)<=(n-1) && (i-j)<=(n-1) && (i+j)<=((n*3)-1)){
					System.out.print(a);
				}
				else {
					System.out.print(" ");
				}
				if(j<n)
					a--;
				else
					a++;
			}
			System.out.println();
		}
	}
}