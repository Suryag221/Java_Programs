import java.util.Arrays;
class CopyElements{
	public static void main(String[] args) {
		int[] a = {10,20,30,40,50};
		int[] b = a;
		int[] c = new int[a.length];
		for(int i=0; i<a.length; i++){
			c[i] = a[i];
		}
		System.out.println(Arrays.toString(c));
	}
}