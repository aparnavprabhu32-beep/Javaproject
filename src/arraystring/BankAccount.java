package arraystring;

public class BankAccount {
	 String accountNumber;
     String holderName;
     double balance;
      
     public BankAccount(String accountNumber, String holderName, double balance) 
     {
         this.accountNumber = accountNumber;
         this.holderName = holderName;
         this.balance = balance;
     }
	public static void main(String[] args) {
		BankAccount acc1 = new BankAccount("1001", "Aparna", 15000);
        BankAccount acc2 = new BankAccount("1002", "Anu", 8000);
        BankAccount acc3 = new BankAccount("1003", "Sneha", 23000);
        acc1.display();
        acc2.display();
        acc3.display();

	}
	public void display() 
	{
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("---------------------------");
    }

}
