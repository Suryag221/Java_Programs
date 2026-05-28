import java.util.Arrays;
class Ziczac{
	public static int[] FindZiczac(int[] a, int [] b){
		int j=0;
		int k=0;
		int [] c=new int[a.length+b.length];

		for(int i=0;i<c.length;i++){

			if(i%2==0 && k<a.length || j>=b.length)
				c[i]=a[k++];
			else
				c[i]=b[j++];
		}
		return c;
	}
	public static void main(String[] args) {
		int []a={1,2};
		int []b={4,5,6,3,8,9};
		System.out.println(Arrays.toString(FindZiczac(a,b)));
	}
}