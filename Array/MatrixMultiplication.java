import java.util.Arrays;
class MatrixMultiplication{
	public static void main(String[] args) {
		int[][] a = {{1,2},{4,5}};
		int[][] b = {{4,2},{6,8}};
		int[][] c = new int[a.length][a.length];

		for(int i=0;i<a[0].length;i++){
			for(int j=0;j<b[0].length;j++){
				for (int k=0; k<b.length; k++ ) {
					c[j][k] = a[j][k]*b[i][k] + a[j][i] * b[i][j];
				}
			}
		}

		System.out.println(Arrays.deepToString(c));
	}
}