import java.util.Arrays;
class Zigzag{
	public static void main(String[] args) {
		int[] a = {10,30,50,60,70,80};
		int[] b = {20,40,50,60};
		int[] c = zigzag(a,b);
		System.out.println(Arrays.toString(c));
	}
	// public static int[] zigzag(int[] a, int[] b){
	// 	int[] c = new int[a.length + b.length];
	// 	int i = 0;
	// 	int j = 0;
	// 	for(int index = 0; index<c.length; index++){
	// 		if(index%2==0 && i<a.length || j>=b.length) c[index] = a[i++];
	// 		else c[index] = b[j++];
	// 	}
	// 	return c;
	// }

	public static int[] zigzag(int[] a, int[] b){
		int[] c = new int[a.length + b.length];
		int j = 0, k =0;
		for (int i=0;i<c.length; i++){
			if(j<a.length) c[i] = a[j++];
			if(k<b.length) c[++i] = b[k++];
		}
		return c;
	}
}