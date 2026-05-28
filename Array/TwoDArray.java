import java.util.Arrays;

public class TwoDArray {
    public static void main(String[] args) {
        int[][] arr = {{10,2,1}, {7,3,4}, {15,5,6}};
        int[][] a = twoDArray(arr);
        System.out.println(Arrays.deepToString(a));
    }
    public static int[][] twoDArray(int[][] arr) {
        int row = arr.length;
        int col = arr[0].length;
        int[][] res = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                res[i][j] = arr[i][j];
            }
        }
        return arr;
    }
}
