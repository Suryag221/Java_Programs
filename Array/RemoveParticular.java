import java.util.Arrays;
class RemoveParticular{
	public static void main(String[] args) {
		int[]a ={10,20,30,40,50};
		int[]b= new int[a.length-1];
		System.out.println(Arrays.toString(FindPos(a,b)));
	}
	public static int[] FindPos(int[]a,int[]b){
		int ind=2;
		int j=0;
		for(int i=0;i<a.length;i++){
			if(ind==i){
				continue;
			}
			else{
			b[j]=a[i];
			j++;
		}
		}
		return b;
	}
}