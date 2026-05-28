class SURYAName{
	public static void main(String[] args) {
		int n=7;
		String name = "SURYA";
		for (int i=1; i<=n ;i++ ) {
			for (int j=1; j<=n ; j++ ) {
				if(i==1 || i == n || i == (n+1)/2 || (j==1 && i<=(n+1)/2) || (j==n && i>=(n+1)/2)) System.out.print(name.charAt(0));
				else System.out.print(" ");
			}
			System.out.println();
		}
		System.out.println();
		for (int i=1; i<=n ;i++ ) {
			for (int j=1; j<=n ; j++ ) {
				if(j==1 || i == n || j==n) System.out.print(name.charAt(1));
				else System.out.print(" ");
			}
			System.out.println();
		}
		System.out.println();
		for (int i=1; i<=n ;i++ ) {
			for (int j=1; j<=n ; j++ ) {
				if(j==1 || i == 1 || i==(n+1)/2 || j==n && i<=(n+1)/2 || (i==j && i>=(n+1)/2)) System.out.print(name.charAt(2));
				else System.out.print(" ");
			}
			System.out.println();
		}
		System.out.println();
		for (int i=1; i<=n ;i++ ) {
			for (int j=1; j<=n ; j++ ) {
				if(i+j == n+1 || i==j && i<=(n+1)/2) System.out.print(name.charAt(3));
				else System.out.print(" ");
			}
			System.out.println();
		}
		System.out.println();
		for (int i=1; i<=n ;i++ ) {
			for (int j=1; j<=n ; j++ ) {
				if(i==1 || i==(n+1)/2 || j==1 || j==n) System.out.print(name.charAt(4));
				else System.out.print(" ");
			}
			System.out.println();
		}
		System.out.println();
		for (int i=1; i<=n ;i++ ) {
			for (int j=1; j<=n ; j++ ) {
				if(i==1 || j==1 || (i==n && j<=(n+1)/2) || (j==(n+1)/2 && i>=(n+1)/2) || (i==(n+1)/2 && j>=(n+1)/2) || (j==n && i>=(n+1)/2) ) System.out.print("*");
				else System.out.print(" ");
			}
			System.out.println();
		}
	}
}