import java.util.Arrays;
class Transpose{
	public static void main(String[] args) {
		int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
		int[][] a = convert(arr);
		System.out.println(Arrays.deepToString(a));
	}
	// public static int[][] convert(int[][] arr){
	// 	int[][] a = new int[arr.length][arr.length];
	// 	for(int i=0;i<arr.length;i++){
	// 		for(int j=0;j<arr.length; j++){
	// 			a[i][j] = arr[j][i];
	// 		}
	// 	}
	// 	return a;
	// }

	public static int[][] convert(int[][] arr){
		int row = arr.length;
		int col = arr[0].length;
		int[][] a = new int[col][row];
		for(int i=0;i<col;i++){
			for(int j=0;j<row; j++){
				a[i][j] = arr[j][i];
			}
		}
		return a;
	}
}