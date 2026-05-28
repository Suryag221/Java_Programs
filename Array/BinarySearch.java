import java.util.Arrays;
public class BinarySearch{
	public static void main(String[]args){
		int[]a={10,30,50,60,40,40,80};
		int key=10;
		if(isSearch(a,key))
			System.out.println("Element is found");
		else
			System.out.println("Not found");
	}
	private static boolean isSearch(int[]a,int key){
		Arrays.sort(a);
		int st=0,end=a.length-1;
		while(st<=end){
			int mid=(st+end)/2;
			if(key==a[mid])
				return true;
			else if(key>a[mid])
				st=mid+1;
			else if(key<a[mid])
				end=mid-1;
		}
		return false;
	}
}