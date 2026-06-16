# 🏧 ATM Interface — Java Console App

OIBSIP Java Internship | Task 3

A console-based ATM Interface built in Java using 5 classes with login, withdrawal, deposit, transfer, and transaction history features.

## Classes

| Class | Purpose |
|-------|---------|
| `Account.java` | Stores user ID, PIN, and balance |
| `TransactionHistory.java` | Keeps record of all transactions |
| `Bank.java` | Manages all accounts |
| `ATM.java` | Handles all ATM operations |
| `Main.java` | Entry point — login and startup |

## Features

- Login with User ID and PIN (3 attempts allowed)
- View Transaction History
- Withdraw money (with balance check)
- Deposit money
- Transfer money to another account
- Quit / logout

## How to Run

**Step 1 — Compile all files**
```
javac *.java
```

**Step 2 — Run**
```
java Main
```

## Demo Accounts

| User ID | PIN | Balance |
|---------|-----|---------|
| user01 | 1111 | Rs. 25,000 |
| user02 | 2222 | Rs. 10,000 |
| user03 | 3333 | Rs. 50,000 |

## Tech Used

- Java 21
- OOP with 5 classes
- Console-based (no external libraries)

---

Built as part of OIBSIP Java Development Internship — Task 3: ATM Interface
