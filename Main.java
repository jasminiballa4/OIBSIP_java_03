// Class 5 — Entry point, handles login and starts ATM

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc   = new Scanner(System.in);
        Bank    bank = new Bank();

        printBanner();

        // Login — 3 attempts allowed
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("  Enter User ID : ");
            String userId = sc.nextLine().trim();

            System.out.print("  Enter PIN     : ");
            String pin = sc.nextLine().trim();

            if (!bank.accountExists(userId)) {
                attempts++;
                System.out.println("  User ID not found. " + (3 - attempts) + " attempt(s) left.\n");
                continue;
            }

            Account account = bank.getAccount(userId);

            if (account.validatePin(pin)) {
                System.out.println();
                System.out.println("  Login successful! Welcome, " + userId + ".");
                System.out.println("  Your balance: Rs. " + String.format("%.2f", account.getBalance()));

                TransactionHistory history = new TransactionHistory();
                ATM atm = new ATM(account, history, bank, sc);
                atm.showMenu();
                return;
            } else {
                attempts++;
                System.out.println("  Wrong PIN. " + (3 - attempts) + " attempt(s) left.\n");
            }
        }

        System.out.println("  Too many failed attempts. Card blocked. Please contact your bank.");
    }

    static void printBanner() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║             ATM INTERFACE                    ║");
        System.out.println("║       OIBSIP Java Internship - Task 3        ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  Demo Accounts:");
        System.out.println("  User ID: user01  |  PIN: 1111  |  Balance: Rs.25000");
        System.out.println("  User ID: user02  |  PIN: 2222  |  Balance: Rs.10000");
        System.out.println();
        System.out.println("========== LOGIN ==========");
    }
}
