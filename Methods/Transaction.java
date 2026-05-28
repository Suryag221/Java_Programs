class CardPayment{
	public void GetCardDetail(){
		System.out.println("Getting CardDetails");
	}
	public void VerifyCvv(){
		System.out.println("Verifying CVV");
	}
}
class Upi{
	public void VerifyUpiId(){
		System.out.println("Verifying UpiId");
	}
	public void VerifyPin(){
		System.out.println("Verifying Pin");
	}
}
class PaymentService{
	public void MakePayment(Object Payment){
		if(Payment instanceof CardPayment){
			CardPayment C1 = (CardPayment) Payment;
			C1.GetCardDetail();
			C1.VerifyCvv();
			System.out.println("payment done by card");
		}
		else if (Payment instanceof Upi) {
			Upi UI = (Upi) Payment;
			UI.VerifyUpiId();
			UI.VerifyPin();
			System.out.println("Payment done by Upi");
		}
		System.out.println();
	}
}
class Transaction{
	public static void main(String[] args) {
		System.out.println("Program starts");
		PaymentService P1 = new PaymentService();
		CardPayment CP = new CardPayment();
		P1.MakePayment(CP);
		Upi UI = new Upi();
		P1.MakePayment(UI);
		System.out.println("Program ends");
	}
}