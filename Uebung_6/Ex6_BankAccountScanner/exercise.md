# Exercise 6: Inheritance + Scanner — Bank Account System

## Topics
Abstract classes, inheritance, Scanner input, loops, polymorphism in practice

This exercise combines everything you've learned about inheritance with Scanner for interactive user input.

## Your Task

### 1. Create an ABSTRACT class `BankAccount`
- `protected` field: `balance` (double), initialized to 0
- `protected` field: `owner` (String)
- Constructor `BankAccount(String owner)`
- Concrete method: `void deposit(double amount)` — adds amount to balance, prints confirmation
- ABSTRACT method: `boolean withdraw(double amount)` — returns true if withdrawal succeeded, false if denied
- Concrete method: `double getBalance()`
- `@Override toString()` → `"Account(<owner>): <balance> EUR"`

### 2. Create `SavingsAccount` extends BankAccount
- Additional field: `double interestRate` (e.g. 0.02 for 2%)
- Additional field: `double minimumBalance` (e.g. 100.0)
- Constructor `SavingsAccount(String owner, double interestRate, double minimumBalance)`
- `@Override withdraw()`:
  - DENY if `(balance - amount) < minimumBalance`
  - Print `"Withdrawal denied: would go below minimum balance of <min>"`
  - Otherwise subtract and confirm
- A method `applyInterest()` that adds `(balance * interestRate)` to balance

### 3. Create `CheckingAccount` extends BankAccount
- Additional field: `double overdraftLimit` (e.g. 500.0)
- Constructor `CheckingAccount(String owner, double overdraftLimit)`
- `@Override withdraw()`:
  - DENY if `(balance - amount) < -overdraftLimit`
  - Print `"Withdrawal denied: would exceed overdraft limit of <limit>"`
  - Otherwise subtract and confirm (balance CAN go negative!)

### 4. In `main()`, use Scanner to build an interactive menu
- First ask user: "Create account — (1) Savings or (2) Checking?"
- Ask for owner name
- Then loop with menu:
  ```
  [1] Deposit  [2] Withdraw  [3] Balance  [4] Quit
  ```
- Read user choice and execute the action
- For deposits/withdrawals, ask for the amount
- Loop until user chooses Quit

## Example Session
```
Create account — (1) Savings or (2) Checking? 1
Enter owner name: Frederic
--- Menu ---
[1] Deposit  [2] Withdraw  [3] Balance  [4] Quit
Choice: 1
Amount: 500
Deposited 500.0 EUR. New balance: 500.0 EUR
Choice: 2
Amount: 450
Withdrawal denied: would go below minimum balance of 100.0
Choice: 2
Amount: 300
Withdrew 300.0 EUR. New balance: 200.0 EUR
Choice: 3
Account(Frederic): 200.0 EUR
Choice: 4
Goodbye!
```

## Hints
- `import java.util.Scanner;`
- `Scanner sc = new Scanner(System.in);`
- `sc.nextLine()` reads a full line (for name)
- `sc.nextInt()` reads an integer (for menu choice)
- `sc.nextDouble()` reads a double (for amount)
- After `nextInt()`/`nextDouble()`, call `sc.nextLine()` to consume the leftover newline character!
- Use a while loop: `while (true) { ... }` and `break` on quit

## Think About
- Both account types share `deposit()` and `getBalance()` — inherited!
- Only `withdraw()` differs — that's why it's abstract
- Could you store either account type in a `BankAccount` variable?
