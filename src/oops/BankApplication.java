package oops;

import java.util.Scanner;

//create Bankapplication class,bankaccount interface with methods account details-name,accountno:,ifsc code,show balance, withdraw and deposit using scanner class


interface BankAccount {
    void setAccountDetails(String name, String accountNo, String ifsc);
    void showAccountDetails();
    void showBalance();
    void deposit(double amount);
    void withdraw(double amount);
}

class Bank implements BankAccount {
    private String name;
    private String accountNo;
    private String ifsc;
    private double balance = 0.0;

    public void setAccountDetails(String name, String accountNo, String ifsc) {
        this.name = name;
        this.accountNo = accountNo;
        this.ifsc = ifsc;
    }

    public void showAccountDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Holder: " + name);
        System.out.println("Account Number: " + accountNo);
        System.out.println("IFSC Code: " + ifsc);
    }

    public void showBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
}
    public class BankApplication {
       
    	public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Bank account = new Bank();

            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Account Number: ");
            String accountNo = sc.nextLine();

            System.out.print("Enter IFSC Code: ");
            String ifsc = sc.nextLine();

            account.setAccountDetails(name, accountNo, ifsc);

            int choice;
            do {
                System.out.println("\n--- Menu ---");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Show Balance");
                System.out.println("4. Show Account Details");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: ₹");
                        double depositAmount = sc.nextDouble();
                        account.deposit(depositAmount);
                        break;
                    case 2:
                        System.out.print("Enter amount to withdraw: ₹");
                        double withdrawAmount = sc.nextDouble();
                        account.withdraw(withdrawAmount);
                        break;
                    case 3:
                        account.showBalance();
                        break;
                    case 4:
                        account.showAccountDetails();
                        break;
                    case 5:
                        System.out.println("Thank you for using BankApplication!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } while (choice != 5);

            sc.close();

	}

}
