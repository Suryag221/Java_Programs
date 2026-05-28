import java.util.Arrays;
class RightRotation{
	public static void main(String[] args) {
		int[] a = {10,20,30,40,50};
		int[] b = rightRotate(a);
		System.out.println(Arrays.toString(b));
	}
	public static int[] rightRotate(int[] a){
		int temp = a[a.length-1];
		for(int i = a.length-1; i>0; i--){
			a[i] = a[i-1];
		}
		a[0] = temp;
		return a;
	}
}