interface Postable{
	abstract public void PostStory();
	abstract public void PostPhoto();
	abstract public void PostVideo();
}
abstract class User{
	public void login(){
		System.out.println("This is the login");
	}
	abstract public void SignUp();
}
class NormalUser extends User implements Postable{
	@Override
	public void SignUp(){
		System.out.println("This is the SignUp");
	}
	@Override
	public void PostStory(){
		System.out.println("This is the PostStory()");
	}
	@Override
	public void PostPhoto(){
		System.out.println("This is the PostPhoto");
	}
	@Override
	public void PostVideo(){
		System.out.println("This is the PostVideo");
	}
}
class BusinessAccountUser extends User implements Postable{
	@Override
	public void SignUp(){
		System.out.println("This is the SignUp");
	}
	@Override
	public void PostStory(){
		System.out.println("This is the PostStory()");
	}
	@Override
	public void PostPhoto(){
		System.out.println("This is the PostPhoto");
	}
	@Override
	public void PostVideo(){
		System.out.println("This is the PostVideo");
	}
	
}
class MultipleAbs{
	public static void main(String[] args) {
		System.out.println("Program starts");
		NormalUser N1 = new NormalUser();
		N1.SignUp();
		N1.PostStory();
		N1.PostPhoto();
		N1.PostVideo();
		BusinessAccountUser B1 = new BusinessAccountUser();
		B1.SignUp();
		B1.PostStory();
		B1.PostPhoto();
		B1.PostVideo();
		System.out.println("Program ends");
	}

}