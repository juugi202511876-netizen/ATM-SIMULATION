package student;
import java.util.Scanner;

class Atm {
    private double balance = 1000;
    private int pin = 1234;

    Scanner sc = new Scanner(System.in);

    public void start() {
        System.out.println("===== Welcome to ATM =====");

        System.out.print("Enter your PIN: ");
        int enteredPin;

        if (sc.hasNextInt()) {
            enteredPin = sc.nextInt();
        } else {
            System.out.println("Invalid PIN input!");
            return;
        }

        if (enteredPin == pin) {
            int choice;

            do {
                System.out.println("\n1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid choice!");
                    sc.next();
                    continue;
                }

                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        checkBalance();
                        break;

                    case 2:
                        deposit();
                        break;

                    case 3:
                        withdraw();
                        break;

                    case 4:
                        System.out.println("Thank you! Visit again.");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (true);

        } else {
            System.out.println("Incorrect PIN!");
        }
    }

    private void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: ");

        if (sc.hasNextDouble()) {
            double amount = sc.nextDouble();

            if (amount > 0) {
                balance += amount;
                System.out.println("Deposit Successful!");
            } else {
                System.out.println("Invalid amount!");
            }
        } else {
            System.out.println("Invalid input!");
            sc.next();
        }
    }

    private void withdraw() {
        System.out.print("Enter amount to withdraw: ");

        if (sc.hasNextDouble()) {
            double amount = sc.nextDouble();

            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawal Successful!");
            } else {
                System.out.println("Insufficient Balance or Invalid Amount!");
            }
        } else {
            System.out.println("Invalid input!");
            sc.next();
        }
    }

    public static void main(String[] args) {
        Atm a = new Atm();
        a.start();
    }
}