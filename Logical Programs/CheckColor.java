import java.util.Scanner;
class CheckColor{
     public static void test(String Color){
		switch(Color){
           case "red" : System.out.println("Stop");
        	break;
	   case "green" : System.out.println("Go");
		break;
           case "yellow" : System.out.println("Slow Down");
		break;
           default : System.out.println("Invalid color");
 
}


        
}
     public static void main(String[] args){
           Scanner scn = new Scanner(System.in);
            System.out.println("Enter the Color:");
            String color = scn.next();
	   color = color.toLowerCase();
            test(color);
	    scn.close();
}
        
}


