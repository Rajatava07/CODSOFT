# ATM Project

A console-based Java application simulating core ATM functionality, built with a clean separation between the bank account data, the ATM's business logic, and the console menu.

## Features
- Check current balance
- Deposit funds (rejects zero/negative amounts)
- Withdraw funds (rejects zero/negative amounts and insufficient balance)
- Starts with a demo balance of $1000.00
- Currency formatted to 2 decimal places throughout
- Graceful handling of non-numeric menu input (won't crash the program)

## Architecture
- `BankAccount` — holds the balance and exposes methods to add/deduct funds
- `ATM` — validates transactions and coordinates with a `BankAccount`
- `Main` — runs the console menu loop and handles user input

## Concepts Used
- Object-Oriented Programming (separate model / logic / UI classes)
- `Scanner` with `InputMismatchException` handling
- Formatted output (`printf` with `%.2f`)

## How to Run
```bash
javac Main.java ATM.java BankAccount.java
java Main
```