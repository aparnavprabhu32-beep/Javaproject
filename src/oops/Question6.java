package oops;

//Create an interface PaymentGateway with methods pay(double amount) and refund(double amount).
//Create 2 classes CreditCard and UPIPayment implementing PaymentGateway

interface PaymentGateway
{
	void pay(double amount);
	void refund(double amount);
}
class CreditCard implements PaymentGateway
{

	@Override
	public void pay(double amount) 
	{
		System.out.println("Paid ₹" + amount + " using Credit Card.");
	}

	@Override
	public void refund(double amount) 
	{
		System.out.println("Refunded ₹" + amount + " to Credit Card.");
	}
	
}
class UPIPayment implements PaymentGateway
{

	@Override
	public void pay(double amount) 
	{
		System.out.println("Paid ₹" + amount + " using UPI.");
	}

	@Override
	public void refund(double amount) 
	{
		System.out.println("Refunded ₹" + amount + " to UPI account.");
	}
	
}

public class Question6 {

	public static void main(String[] args) {
	
		CreditCard cc = new CreditCard();
        UPIPayment upi = new UPIPayment();

        cc.pay(1500);
        cc.refund(500);

        upi.pay(800);
        upi.refund(300);
	
		

	}

}
