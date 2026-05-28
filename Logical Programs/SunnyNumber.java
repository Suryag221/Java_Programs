import java.util.Scanner; 
class SunnyNumber{
 public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
	System.out.println("Enter your number:");
	int a = sc.nextInt();
         int sq = a +1;
         boolean flag = false;
        for(int i=1; i<=sq/2;i++){
            if(i*i== sq){
                flag = true;
                break;
            }
            if(flag){
                 System.out.println("It is a summary number");
            }
           else{
                System.out.println("It is not a summary number");
               
           }
        }
      
    }
}