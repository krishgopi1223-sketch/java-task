import java.util.Scanner;

class BankAccount {
    private int accountNumber;
    private String holderName;
    private double balance;

    BankAccount(int number, String name, double amount) {
        accountNumber = number;
        holderName = name;
        balance = amount;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Amount");
        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    double getBalance() {
        return balance;
    }

    void displayDetails() {
        System.out.println("Account Holder: " + holderName);
        System.out.println("Final Balance: " + (int)balance);
    }
}

public class Bank{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();

        double balance = sc.nextDouble();
        double deposit = sc.nextDouble();
        double withdraw = sc.nextDouble();

        BankAccount b = new BankAccount(number, name, balance);

        b.deposit(deposit);
        b.withdraw(withdraw);

        b.displayDetails();
    }
}