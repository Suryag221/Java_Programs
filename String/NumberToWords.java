import java.util.Scanner;
import java.util.Arrays;
class NumberToWords{
	public static void main(String[] args) {
		// while(true){
		// Scanner scn = new Scanner(System.in);
		// System.out.println("\nA. Find the Word..");
		// System.out.println("B. Exit..");
		// char value = scn.next().toUpperCase().charAt(0);
		// 	switch(value){
		// 		case 'A': System.out.print("Enter the Value : ");
		// 				  int num = scn.nextInt();
		// 				  convert(num);
		// 				  break;
		// 		case 'B': System.out.println("Exiting..");
		// 				  System.exit(0);
			
		// 	}
		// }

		Scanner scn = new Scanner(System.in);
		while(true){
			System.out.print("Enter the Value : ");
			int num = scn.nextInt();
			convert(num);
		}
	}
	public static void convert(int num){
		String[] s1 = {"","One","Two","Three","Four","Five","Six","Seven","Eight","Nine","Ten"};
		String[] s2 = {"","Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen","Nineteen"};
		String[] s3 = {"","Ten","Twenty","Thirty","Forty","Fifty","Sixty","Seventy","Eighty","Ninety"};
		String s4 = "Hundred";
		String s5 = "Thousand";

		if(num==0){
			System.out.println(num + " --> Zero");
		}
		else if(num<=10){
			System.out.println(num + " --> " + s1[num]);
		}
		else if(num<20){
			int rem = num%10;
			System.out.println(num + " --> " + s2[rem]);
		}
		else if(num<100){
			int temp = num;
			int a = temp%10;
			int b = temp/10;
			System.out.println(num + " --> " + s3[b] + " " +s1[a]);
		}
		else if(num<1000){
			int temp=num;
			int[] a = new int[3];
			for(int i=0;i<a.length;i++){
				a[i] = temp%10;
				temp/=10;
			}
			if(a[0]!=0 || a[1]!=0)
			System.out.println(num + " --> " + s1[a[2]] + " " + s4 + " and " + s3[a[1]] + " " + s1[a[0]]);
			else
			System.out.println(num + " --> " + s1[a[2]] + " " + s4);
		}
		else if(num<10000){
			int temp=num;
			int[] a = new int[4];
			for(int i=0;i<a.length;i++){
				a[i] = temp%10;
				temp/=10;
			}
			if(a[0]!=0 ||(a[1]!=0 && a[2]!=0))
			System.out.println(num + " --> " + s1[a[3]] + " " + s5 + " " + s1[a[2]] + " " + s4 + " and " + s3[a[1]] + " " +s1[a[0]]);
			else if(a[1]!=0 || a[2]!=0)
			System.out.println(num + " --> " + s1[a[3]] + " " + s5 + " and " + s1[a[2]] + " " + s4);
			else	
				System.out.println(num + " --> " + s1[a[3]] + " " + s5);
		}
		else if(num==10000){
			System.out.println(num + " --> " + s1[10] + " " + s5);
		}
	}

	public static void convert(int num) {

    String[] ones = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};
    String[] tens = {"", "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    String[] teens = {"Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen",
                      "Seventeen", "Eighteen", "Nineteen"};

    if (num == 0) {
        System.out.println("0 --> Zero");
        return;
    }

    String result = "";

    // Thousands
    if (num >= 1000) {
        int th = num / 1000;
        result += ones[th] + " Thousand";
        num = num % 1000;
        if (num > 0) result += " ";
    }

    // Hundreds
    if (num >= 100) {
        int h = num / 100;
        result += ones[h] + " Hundred";
        num = num % 100;
        if (num > 0) result += " and ";
    }

    // Tens + Ones (including teens)
    if (num >= 20) {
        int t = num / 10;
        result += tens[t];
        int o = num % 10;
        if (o > 0) result += " " + ones[o];
    }
    else if (num >= 10) {  
        result += teens[num - 10];  // 10 to 19
    }
    else if (num > 0) { 
        result += ones[num]; 
    }

    System.out.println(result);
}

}