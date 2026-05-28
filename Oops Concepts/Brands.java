class AndroidOs{
	public void ShowHomeScreen(){
		System.out.println("Show 5 Application");
	}
}
class Samsung extends AndroidOs{
	@Override
	public void ShowHomeScreen(){
		System.out.println("Show 10 Application");
	}
}
class Oppo extends AndroidOs{
	@Override
	public void ShowHomeScreen(){
		System.out.println("Show 5 Application and 2 widget");
	}
}
class Pixels extends AndroidOs{
	@Override
	public void ShowHomeScreen(){
		System.out.println("Show 5 Application");
	}

}
class Brands{
	public static void main(String[] args) {
		System.out.println("program starts");
		AndroidOs A1 = new AndroidOs();
		A1.ShowHomeScreen();
		Samsung S1 = new Samsung();
		S1.ShowHomeScreen();
		Oppo O1 = new Oppo();
		O1.ShowHomeScreen();
		Pixels P1 = new Pixels();
		P1.ShowHomeScreen();
	}
}