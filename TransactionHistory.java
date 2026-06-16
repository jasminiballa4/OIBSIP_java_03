// Class 2 — Keeps a record of all transactions

import java.util.ArrayList;

public class TransactionHistory {

    private ArrayList<String> history = new ArrayList<>();

    public void addRecord(String record) {
        history.add(record);
    }

    public void printHistory() {
        if (history.isEmpty()) {
            System.out.println("  No transactions yet.");
        } else {
            System.out.println("  Date/Time               Type          Amount");
            System.out.println("  -----------------------------------------------");
            for (String record : history) {
                System.out.println("  " + record);
            }
        }
    }
}
