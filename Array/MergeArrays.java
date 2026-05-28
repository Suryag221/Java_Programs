import java.util.Arrays;
class MergeArrays{
	public static void main(String[] args) {
		int[]a = {10,20,30,4,245,245,3245,47};
		int[]b= {40,50,};
		System.out.println(Arrays.toString(FindMerge(a,b)));
	}
	public static int[] FindMerge(int[]a,int[]b){
		int[]c = new int[a.length+b.length];
		int index=0;
		for(int i=0;i<a.length;i++){
			c[index++]=a[i];
		}
		for(int i=0;i<b.length;i++){
			c[index++]=b[i];
		}
		return c;
	}
}