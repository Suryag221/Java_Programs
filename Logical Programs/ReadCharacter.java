import java.util.Scanner;
class ReadCharacter{
	public static void readCharacter(char a){
		if(a>='a' && a<='z' || a>='A' && a<='Z'){
			if(a>='a' && a<='z'){
				System.out.println(a + ": is the LowerCase");
			}
			else if(a>='A' && a<='Z'){
				System.out.println(a + ": is the UpperCase");
			}
		}
	}
	public static void main(String [] args){
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the Character value:");
		char a = scn.next().charAt(0);
		readCharacter(a);
		scn.close();

	}
}