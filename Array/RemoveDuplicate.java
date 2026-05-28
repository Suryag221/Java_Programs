import java.util.LinkedHashSet;
import java.util.Arrays;
class RemoveDuplicate{
	public static void main(String[] args) {
		int[]a ={10,20,30,40,50,50,20};
		int[]b=FindDup(a);
		
		for(int i=0;i<a.length;i++){
			if(a[i]!=Integer.MAX_VALUE){
				System.out.println(a[i]);
			}
		}
	}

	public static int[] FindDup(int[]a){
		for(int i=0;i<a.length;i++){
			for(int j=i+1;j<a.length;j++){
				if(a[i]==a[j]){
					a[j]=Integer.MAX_VALUE;
				}
			}
		}
		return a;
	}


}
	// public static LinkedHashSet<Integer> FindDup(int[]a){
	// 	LinkedHashSet<Integer> linked = new LinkedHashSet<Integer>();
	// 	for(int i=0;i<a.length;i++){
	// 		linked.add(a[i]);
	// 	}
	// 	return linked;
	// }
