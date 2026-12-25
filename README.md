# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

- **Name:** Benjamin Adjei-Duah Nelson
- **Student ID:** <22490860>
- **Repository:** [https://github.com/<your-username>/dcit201-assignment1-java-<22490860>](https://github.com/Anelbe001/dcit201-assignment1-java--22490860-.git)

## How to Run Each Question
- **Q1:** `cd q1-encapsulation && javac *.java && java WalletTest`
- **Q2:** `cd q2-inheritance && javac *.java && java VehicleTest`
- **Q3:** `cd q3-polymorphism && javac *.java && java PayrollTest`
- **Q4:** `cd q4-abstraction && javac *.java && java NotificationTest`

## Output
*(

Valid deposit (6000): true
Invalid deposit (-50): false
Withdraw wrong PIN: false
Successful withdraw (1000): true
Transfer to w2 (500): true
Withdraw > balance (5000): false
Withdraw breaking daily limit (4000): false
Change PIN (wrong old): false
Change PIN (valid): true
Caught invalid phone: Phone number must be 10 digits starting with 0.

Final Wallets:
Ama Mensah (024****567): GHS 4500.00
Kwame Boateng (055****543): GHS 500.00
Ama transactions: 3
Kwame transactions: 1)*

## Written Answers

### Question 1: Encapsulation
`MoMoWallet` has no `setBalance()` so that no outside code can arbitrarily change the balance without passing validation rules (positive deposit, valid PIN, sufficient funds, and daily limit). It has no `getPin()` to prevent sensitive credentials from leaking. If `balance` were `public`, anyone could write `wallet.balance = 999999` or `-500`, bypassing transaction counting, PIN checks, and daily limits.

### Question 2: Inheritance
**Class Hierarchy:**
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
