/*
Banking Application 💰

Classes: BankAccount, CheckingAccount, SavingsAccount.
Use inheritance for account types.
Encapsulation for balance (private + getters/setters).
Store accounts in a Map<String, BankAccount>.
 */

public class Main {
    public static void main(String[] args) {
        BankingSystem bank = new BankingSystem();

        // Create accounts
        CheckingAccount ca = new CheckingAccount("CHK1001", 500, 200);
        SavingsAccount sa = new SavingsAccount("SAV2001", 1000, 0.05);

        // Store in BankingSystem
        bank.addAccount(ca);
        bank.addAccount(sa);

        // Transactions
        ca.deposit(200);
        ca.withdraw(800);  // Uses overdraft

        sa.deposit(500);
        sa.applyInterest(); // Adds 5% interest

        // Retrieve by account number
        BankAccount acc = bank.getAccount("CHK1001");
        System.out.println("Final Balance (CHK1001): $" + acc.getBalance());
        System.out.println("Banking Application\n Made By Sajid Hussain" );
        System.out.println(" Good Bye " );

    }
}