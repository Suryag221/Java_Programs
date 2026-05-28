import java.util.Scanner;
class StringUpperCase{
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.print("enter the sentence..");
		String str = scn.nextLine();
		convert(str);
	}
	public static void convert(String str){
		String value = "";
		char ch = str.charAt(0);
		if(ch>='a'  && ch<='z') ch-=32;
		value += ch;
		if(str.charAt(1)!=' ') value += str.charAt(1);

		for(int i = 1; i<str.length()-1; i++){
			if(str.charAt(i)!=' '){
				value+=str.charAt(i+1);
			}
			else if(str.charAt(i)==' '){
				value +="";
				char c = str.charAt(i+1);
				if(c>='a' && c<='z') c-=32;
				value += c;
			}
		}
		System.out.println(value);
	}
}