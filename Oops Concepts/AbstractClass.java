abstract class Account{
	abstract public void CreateAccount();
	abstract public void CloseAccount();
}
class Saving extends Account{
	@Override
	public void CreateAccount(){
		System.out.println("This is CreateAccount() of Saving class");
	}
	public void CloseAccount(){
		System.out.println("This is CloseAccount() of Saving class");
	}
}
class Loan extends Account{
	@Override
	public void CreateAccount(){
		System.out.println("This is CreateAccount() of Loan class");
	}
	public void CloseAccount(){
		System.out.println("This is CreateAccount() of Loan ");
	}
}
class AbstractClass{
	public static void main(String[] args) {
		System.out.println("Program start..");

		Saving S1 = new Saving();
		S1.CreateAccount();
		S1.CloseAccount();

		Loan L1 = new Loan();
		L1.CreateAccount();
		L1.CloseAccount();

		System.out.println("Program ends..");
	}
}