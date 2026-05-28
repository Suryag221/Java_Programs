class Account{
	double roi;
	double Chargers;

	public Account(double roi,double Chargers){
		this.roi = roi;
		this.Chargers = Chargers;
	}

	public void ShowAccountDetails(){
		System.out.println("ROI :" + roi);
		System.out.println("Chargers :" + Chargers);
	}
}
class Savings extends Account{
	double balance;

	public Savings(double balance){
		super(72.3,100);
		this.balance = balance;
	}
	public void withdraw(double amount){
		balance = balance - amount;
		System.out.println("This is the withdraw amount:" + balance);
	}
	public void deposit(double amount){
		balance = balance  + amount;
		System.out.println("This is  the deposit amount :" + balance);
	}
	public void checkbalance(){
		System.out.println("The balance amount :" + balance);
	}
}
class Loan extends Account{
	double LoanAmount;
	String LoanType;

	public Loan(double LoanAmount,String LoanType){
		super(73.3,732);
		this.LoanAmount = LoanAmount;
		this.LoanType = LoanType;
	}
	public void deposit(double amount){
		LoanAmount = LoanAmount - amount;
		System.out.println("This is the LoanAmount deposit :" + LoanAmount);
	}
	public void ShowDueDetails(){
		System.out.println("Your loan due amount is:" + LoanAmount);
	}
}
class BankAccounts{
	public static void main(String[] args) {
	System.out.println("Program starts..");

	Savings Svg = new Savings(500);
	Svg.ShowAccountDetails();
	Svg.checkbalance();
	Svg.withdraw(100);
	Svg.checkbalance();
	Svg.deposit(500);
	Svg.checkbalance();
	Loan L1 = new Loan(10000,"HouseLoan");
	L1.ShowDueDetails();
	L1.deposit(2000);
	L1.ShowDueDetails();

	System.out.println("Program ends..");
		
	}
	
}