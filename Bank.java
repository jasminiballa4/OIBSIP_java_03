// Class 3 — Manages all accounts in the bank

import java.util.HashMap;

public class Bank {

    private HashMap<String, Account> accounts = new HashMap<>();

    public Bank() {
        // Pre-loaded demo accounts
        accounts.put("user01", new Account("user01", "1111", 25000.00));
        accounts.put("user02", new Account("user02", "2222", 10000.00));
        accounts.put("user03", new Account("user03", "3333", 50000.00));
    }

    public Account getAccount(String userId) {
        return accounts.get(userId);
    }

    public boolean accountExists(String userId) {
        return accounts.containsKey(userId);
    }
}
