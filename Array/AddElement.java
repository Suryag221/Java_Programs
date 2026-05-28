import java.util.Scanner;
import java.util.Arrays;
class AddElement{
	public static void main(String[] args) {
	int[] a = {10,20,40,50};
	Scanner scn = new Scanner(System.in);	
	System.out.print("Enter the index : ");
	int index = scn.nextInt();
	System.out.print("Enter the Value : ");
	int element = scn.nextInt();
	int[] b = add(a, index, element);
	System.out.println(Arrays.toString(b));
	}
	public static int[] add(int[] arr, int index, int element){
		int b[] = new int[arr.length+1];
		b[index] =element;
		for (int i=0; i<arr.length ;i++ ) {
			if(i<index) b[i] = arr[i];
			else if(i>=index) b[i+1] = arr[i];
		}
		System.out.println("ELement Added..");
		return b;
	}
}