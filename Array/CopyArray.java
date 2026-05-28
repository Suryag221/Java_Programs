import java.util.Arrays;
class CopyArray{
	public static void main(String[] args) {
		int[]a={10,20,30,40,50};
		System.out.println(Arrays.toString(FindArray(a)));
	}
	public static int[] FindArray(int[]a){
		int[]b= new int[a.length];
		for(int i=0;i<=a.length-1;i++){
			if(i<a.length){
			b[i]=a[i];
		}
		}
		return b;
	}
}