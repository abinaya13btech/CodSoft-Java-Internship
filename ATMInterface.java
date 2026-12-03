import java.util.Scanner;

// Bank Account Class
class BankAccount {

    private double balance;

    // Constructor
    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    // Check balance
    public double checkBalance() {
        return balance;
    }

    // Deposit money
    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance = balance + amount;
        return true;
    }

    // Withdraw money
    public boolean withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance = balance - amount;
        return true;
    }
}

// ATM Interface Class
public class ATMInterface {

    // Get valid menu choice
    public static int getChoice(Scanner sc) {

        while (true) {

            System.out.print("Enter your choice: ");
            String input = sc.nextLine();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= 1 && choice <= 4) {
                    return choice;
                }
                else {
                    System.out.println(
                        "Please select between 1 and 4."
                    );
                }

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Enter a number."
                );
            }
        }
    }

    // Get amount from user
    public static double getAmount(Scanner sc) {

        while (true) {

            System.out.print("Enter amount: ");
            String input = sc.nextLine();

            try {
                double amount = Double.parseDouble(input);

                if (Double.isFinite(amount)) {
                    return amount;
                }
                else {
                    System.out.println("Enter a valid amount.");
                }

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Enter a valid amount."
                );
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount(10000);

        int choice;

        System.out.println("================================");
        System.out.println("       WELCOME TO ATM");
        System.out.println("================================");

        do {

            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            choice = getChoice(sc);

            switch (choice) {

                case 1:

                    System.out.println(
                        "Available Balance: Rs."
                        + account.checkBalance()
                    );

                    break;

                case 2:

                    double depositAmount = getAmount(sc);

                    if (account.deposit(depositAmount)) {

                        System.out.println(
                            "Money deposited successfully!"
                        );

                        System.out.println(
                            "New Balance: Rs."
                            + account.checkBalance()
                        );
                    }
                    else {
                        System.out.println(
                            "Invalid deposit amount!"
                        );
                    }

                    break;

                case 3:

                    double withdrawAmount = getAmount(sc);

                    if (withdrawAmount <= 0) {

                        System.out.println(
                            "Invalid withdrawal amount!"
                        );
                    }
                    else if (
                        withdrawAmount > account.checkBalance()
                    ) {

                        System.out.println(
                            "Insufficient Balance!"
                        );
                    }
                    else {

                        account.withdraw(withdrawAmount);

                        System.out.println(
                            "Please collect your cash."
                        );

                        System.out.println(
                            "Remaining Balance: Rs."
                            + account.checkBalance()
                        );
                    }

                    break;

                case 4:

                    System.out.println(
                        "Thank you for using ATM!"
                    );

                    break;
            }

        } while (choice != 4);

        sc.close();
    }
}