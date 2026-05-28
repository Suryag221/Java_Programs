import java.util.Arrays;
class MoveLeftAndRight{
	public static void main(String[] args) {
		int[] a = {-1,2,-3,4,-5,-10,-30};
		int[] b = new int[a.length];
		int j= 0;
		int right = a.length-1;
		for(int i=0;i<a.length;i++){
			if(a[i]<0){
				b[j++] = a[i];
				
			}
		for(int i=0;i<a.length;i++){
			if(a[i]>=0){
				b[j++] = a[i];
				
			}
		
			
			
		}
		System.out.println(Arrays.toString(b));

}
