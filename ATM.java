// Class 4 — Handles all ATM operations

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ATM {

    private Account           account;
    private TransactionHistory history;
    private Bank               bank;
    private Scanner            sc;
    private DateTimeFormatter  formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ATM(Account account, TransactionHistory history, Bank bank, Scanner sc) {
        this.account = account;
        this.history = history;
        this.bank    = bank;
        this.sc      = sc;
    }

    // ── Show Menu ──────────────────────────────
    public void showMenu() {
        while (true) {
            System.out.println();
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║            ATM MAIN MENU             ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Transaction History              ║");
            System.out.println("║  2. Withdraw                         ║");
            System.out.println("║  3. Deposit                          ║");
            System.out.println("║  4. Transfer                         ║");
            System.out.println("║  5. Quit                             ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.printf ("   Current Balance: Rs. %.2f%n", account.getBalance());
            System.out.println();
            System.out.print("  Choose an option (1-5): ");

            String choice = sc.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1" -> showHistory();
                case "2" -> withdraw();
                case "3" -> deposit();
                case "4" -> transfer();
                case "5" -> {
                    System.out.println("  Thank you for using our ATM. Goodbye!");
                    System.out.println("  Please collect your card.");
                    System.exit(0);
                }
                default -> System.out.println("  Invalid option. Please choose between 1 and 5.");
            }
        }
    }

    // ── Transaction History ────────────────────
    private void showHistory() {
        System.out.println("========== TRANSACTION HISTORY ==========");
        history.printHistory();
        System.out.println("=========================================");
    }

    // ── Withdraw ───────────────────────────────
    private void withdraw() {
        System.out.println("========== WITHDRAW ==========");
        System.out.printf("  Available Balance: Rs. %.2f%n", account.getBalance());
        System.out.print("  Enter amount to withdraw: Rs. ");

        double amount = getAmount();
        if (amount <= 0) return;

        if (amount > account.getBalance()) {
            System.out.println("  Insufficient balance. Transaction cancelled.");
            return;
        }

        account.withdraw(amount);
        String record = now() + "   Withdrawal     Rs. " + String.format("%.2f", amount);
        history.addRecord(record);
        System.out.printf("  Rs. %.2f withdrawn successfully.%n", amount);
        System.out.printf("  Remaining Balance: Rs. %.2f%n", account.getBalance());
    }

    // ── Deposit ────────────────────────────────
    private void deposit() {
        System.out.println("========== DEPOSIT ==========");
        System.out.print("  Enter amount to deposit: Rs. ");

        double amount = getAmount();
        if (amount <= 0) return;

        account.deposit(amount);
        String record = now() + "   Deposit        Rs. " + String.format("%.2f", amount);
        history.addRecord(record);
        System.out.printf("  Rs. %.2f deposited successfully.%n", amount);
        System.out.printf("  New Balance: Rs. %.2f%n", account.getBalance());
    }

    // ── Transfer ───────────────────────────────
    private void transfer() {
        System.out.println("========== TRANSFER ==========");
        System.out.print("  Enter recipient's User ID: ");
        String toUserId = sc.nextLine().trim();

        if (toUserId.equals(account.getUserId())) {
            System.out.println("  Cannot transfer to your own account.");
            return;
        }

        if (!bank.accountExists(toUserId)) {
            System.out.println("  Account not found. Please check the User ID.");
            return;
        }

        System.out.printf("  Your Balance: Rs. %.2f%n", account.getBalance());
        System.out.print("  Enter amount to transfer: Rs. ");

        double amount = getAmount();
        if (amount <= 0) return;

        if (amount > account.getBalance()) {
            System.out.println("  Insufficient balance. Transaction cancelled.");
            return;
        }

        Account recipient = bank.getAccount(toUserId);
        account.withdraw(amount);
        recipient.deposit(amount);

        String record = now() + "   Transfer       Rs. " + String.format("%.2f", amount) + " → " + toUserId;
        history.addRecord(record);

        System.out.printf("  Rs. %.2f transferred to %s successfully.%n", amount, toUserId);
        System.out.printf("  Remaining Balance: Rs. %.2f%n", account.getBalance());
    }

    // ── Helpers ────────────────────────────────
    private double getAmount() {
        try {
            double amount = Double.parseDouble(sc.nextLine().trim());
            if (amount <= 0) {
                System.out.println("  Amount must be greater than 0.");
                return 0;
            }
            return amount;
        } catch (NumberFormatException e) {
            System.out.println("  Invalid amount entered.");
            return 0;
        }
    }

    private String now() {
        return LocalDateTime.now().format(formatter);
    }
}
