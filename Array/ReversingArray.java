import java.util.Arrays;
class ReversingArray{
	public static void main(String[] args) {
		int[]a={10,20,30,40,50};
		System.out.println(Arrays.toString(FindRev(a)));
	}
	public static int[] FindRev(int[]a, int[]b){
		int[]b= new int[a.length];
		int j=0;
		for(int i=a.length-1;i>=0;i--){
			b[j]=a[i];
			j++;
		}
		return b;
	}
}