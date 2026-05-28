class Restaurant{
	String Name;
	String Loc;
	double Rating;
	static double DelvFees=30;
	static String AppName="J-Eats";
	public Restaurant(String Name,String Loc,double Rating){
		this.Name=Name;
		this.Loc=Loc;
		this.Rating=Rating;
	}
	public void ShowDetails(){
		System.out.println("AppName:" + AppName);
		System.out.println("DelvFees:" + DelvFees);
		System.out.println("Rating:" + Rating);
		System.out.println("Loc :" + Loc);
		System.out.println("Name :" + Name);
	}
}
class Constructor2{
	public static void main(String[] args) {
		System.out.println("Program starts..");
		Restaurant R1=new Restaurant("Pizzahunt","Bangalore",4.5);
		R1.ShowDetails();
		System.out.println("R1:" + R1);
		Restaurant R2= new Restaurant("Burgar","Vellore",5.5);
		R2.ShowDetails();
		System.out.println("R2: "+ R2);
		System.out.println("Program ends..");
	}
}