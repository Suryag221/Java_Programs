import java.util.Arrays;
class AddElementSwap{
	public static void main(String[] args) {
		int[]a ={10,20,40,50};
		int[]b= new int[a.length+1];
		System.out.println(Arrays.toString(FindPos(a,b)));
	}
	public static int[] FindPos(int[]a,int[]b){
		int ind=2;
		int ele=30;
		int j=0;
		for(int i=0;i<a.length;i++){
			if(ind==i){
				b[j]=ele;
				j++;
			}
			b[j]=a[i];
			j++;
		}
		return b;
	}
}