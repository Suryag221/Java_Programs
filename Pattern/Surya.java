
class Surya{
	public static void main(String[] args){
		int n = 11;
		String str = "Surya";
		int index = 0;
		for(int i=1; i<=n; i++){
			for(int j=1; j<=n; j++){
				if(i==1 || i == n || i == (n+1)/2 || (j==1 && i<=(n+1)/2) || (j==n && i>=(n+1)/2)){
					System.out.print(str.charAt(index));
					if(index>=0 && index<str.length()-1)
						index++;
					else
						index = 0;
				}
				else 
					System.out.print(" ");
			}
			System.out.println();
		}
	}
}