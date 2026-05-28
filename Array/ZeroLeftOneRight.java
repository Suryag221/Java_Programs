import java.util.Arrays;
class ZeroLeftOneRight{
	public static void main(String[] args) {
		int[]a = {0,0,1,0,1,0};
		int [] b = new int[a.length];
		int left =0;
		int right = a.length-1;

		for(int i=0;i<a.length;i++){
			if(a[i]==0){
				b[left]=a[i];
				left++;
			}
			else{
				b[right] = a[i];
				right--;
			}

		}
		System.out.println(Arrays.toString(b));
	}
}