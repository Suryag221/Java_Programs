import java.util.Arrays;
class leftRotation{
	public static void main(String[] args) {
		int[] a = {10,20,30,40,50};
		int[] b = leftRotate(a);
		System.out.println(Arrays.toString(b));
	}
	public static int[] leftRotate(int[] a){
		int temp = a[0];
		for(int i=0; i<a.length-1; i++){
			a[i] = a[i+1];
		}
		a[a.length-1]=temp;
		return a;
	}
}