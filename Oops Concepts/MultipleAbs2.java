interface FilterFeatures{
	abstract public void SpamFilter();
}
interface PriorityInbox{
	abstract public void ShowInbox();
}
abstract class GmailUser{
	abstract public void SignUp();
	abstract public void AllocateStorage();
}
class FreeUser extends GmailUser implements FilterFeatures{
	@Override
	public void SpamFilter(){
		System.out.println("This is SpamFilter() of FreeUser");
	}
	@Override
	public void SignUp(){
		System.out.println("This is SignUp() of FreeUser");
	}
	@Override
	public void AllocateStorage(){
		System.out.println("AllocateStorage is 5GB");
	}

}
class PaidUser extends GmailUser implements FilterFeatures,PriorityInbox{
	@Override
	public void SpamFilter(){
		System.out.println("This is SpamFilter() of PaidUser");
	}
	@Override
	public void SignUp(){
		System.out.println("This is SignUp() of PaidUser");
	}
	@Override
	public void AllocateStorage(){
		System.out.println("AllocateStorage is 100GB");
	}
	@Override
	public void ShowInbox(){
		System.out.println("This is ShowInbox() of PaidUser");
	}
}
class MultipleAbs2{
		public static void main(String[] args) {
		System.out.println("Program starts");
		FreeUser FU = new FreeUser();
		FU.SpamFilter();
		FU.SignUp();
		FU.AllocateStorage();
		PaidUser PU = new PaidUser();
		PU.SpamFilter();
		PU.SignUp();
		PU.AllocateStorage();
		PU.ShowInbox();

		System.out.println("Program ends");
	}
}