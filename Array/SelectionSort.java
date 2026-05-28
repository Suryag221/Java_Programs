import java.util.Arrays;
class SelectionSort{
	public static void main(String[] args) {
		int[] arr = {2,3,12,4,34,6};
		for (int i=0; i<arr.length-1;i++ ) {
			int index = i;
			for(int j=i+1; j<arr.length; j++){
				if(arr[index]<arr[j]){
					index = j;
				}
			}
			int temp = arr[i];
			arr[i] = arr[index];
			arr[index] = temp;
		}
		System.out.println(Arrays.toString(arr));
	}
}