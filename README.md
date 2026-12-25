# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

- **Name:** Benjamin Adjei-Duah Nelson
- **Student ID:** 22490860
- **Repository:** https://github.com/Anelbe001/dcit201-assignment1-java--22490860-

## How to run

Each question compiles and runs on its own (no packages). Requires JDK 17 or newer.

| Question | Commands |
|---|---|
| Q1 Encapsulation | `cd q1-encapsulation && javac *.java && java WalletTest` |
| Q2 Inheritance | `cd q2-inheritance && javac *.java && java VehicleTest` |
| Q3 Polymorphism | `cd q3-polymorphism && javac *.java && java PayrollTest` |
| Q4 Abstraction | `cd q4-abstraction && javac *.java && java NotificationTest` |

---

## Question 1: Encapsulation (MoMo Wallet)

### Output
```
--- Deposits ---
Deposit 1500 (valid): true
Deposit -50 (invalid): false
Deposit 0 (invalid): false
--- Withdrawals ---
Withdraw 100, wrong PIN: false
Withdraw 300, correct PIN: true
Balance now: 1200.0
--- Transfer ---
Ama -> Kofi 200: true
Transfer to null: false
Transfer to self: false
Transfer with wrong PIN: false
--- Larger than balance ---
Withdraw 99999: false
--- Daily limit ---
Withdraw 4000: true
Withdraw 1000 (breaks 5000 limit): false
Transfer 600 (also breaks limit): false
--- PIN change ---
Change PIN, wrong old PIN: false
Change PIN, new PIN too short: false
Change PIN, valid: true
Old PIN no longer works: false
New PIN works: true
--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
--- Final state ---
Ama Mensah (024****567): GHS 6990.00 | transactions: 6
Kofi Boateng (055****543): GHS 200.00 | transactions: 1
```

### Why no `setBalance()` and no `getPin()`?
A setter for the balance would let any code anywhere write `wallet.setBalance(1000000)` and skip every rule the class enforces (positive amounts, correct PIN, enough funds, daily limit). The balance must only change through `deposit`, `withdraw` and `transfer`, which check those rules and update `transactionCount` and `withdrawnToday` at the same time. A `getPin()` would hand the secret to every other class, so anyone holding a wallet object could read it and then withdraw. Instead the PIN is only ever *compared* inside the class (`withdraw`, `changePin`) and never returned.

If `balance` were `public`, any class could set it directly (`w.balance = 1e9`), make it negative, or change it without the transaction count and daily-limit tracking being updated. The wallet could not guarantee that its data was valid, and a bug anywhere in the program could silently corrupt money.

---

## Question 2: Inheritance (Transport Fares)

### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
  Fare for 20 km: GHS 18.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 42.00
Reg: AS-4321-22 | Capacity: 60 | Company: OA Travel
  Fare for 20 km: GHS 50.00
Reg: GW-8765-25 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 90.00
```

### Class hierarchy
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Overriding `getRegistrationNumber()` in `Taxi`
I added this method to `Taxi`:
```java
@Override
public String getRegistrationNumber() { return "X"; }
```
and got this compiler error:
```
Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```
**Explanation:** `getRegistrationNumber()` is declared `final` in `Vehicle`. A `final` method cannot be overridden, so every subclass must use the single version in `Vehicle`. This guarantees that a vehicle's registration number is always reported the same way. (I removed the test method afterwards so the project compiles.)

---

## Question 3: Polymorphism (Staff Payroll)

### Output
```
--- Staff ---
[S001] Ama Mensah | Salaried | GHS 4500.00
[H002] Kofi Boateng | Hourly | GHS 2850.00
[C003] Esi Owusu | Commission | GHS 3500.00
[I004] Yaw Asante | Intern | GHS 1200.00

Total payroll: GHS 12050.00

--- Bonus for Ama Mensah ---
Default (10%): GHS 450.00
Custom (15%): GHS 675.00

--- describe() ---
Ama Mensah is on a fixed amount.
Kofi Boateng worked 180.0 hours.
Esi Owusu sold GHS 30000.00.
Yaw Asante is on a fixed amount.
```

### Compile-time vs run-time polymorphism
- **Compile-time (static) polymorphism:** the two overloaded methods `Payroll.calculateBonus(Employee)` and `Payroll.calculateBonus(Employee, double)`. The compiler chooses which one to call from the number and types of the arguments.
- **Run-time (dynamic) polymorphism:** the overridden methods `calculatePay()` and `getRole()` in `HourlyEmployee`, `CommissionEmployee` and `Intern`, called through `Employee` references (in `Employee.toString()`, in `Payroll.totalPayroll()`, and in the loop in `PayrollTest`). The version that runs depends on the actual object, which is only known when the program runs.

### Why does each employee print the right role when the array type is `Employee[]`?
The array type only decides which methods can be *called* (those declared in `Employee`). Which version is *executed* is decided by the real object in each slot, using dynamic dispatch. `toString()` calls `getRole()` and `calculatePay()`, and Java looks up those methods on the real object (`HourlyEmployee`, `Intern`, and so on), so each one prints its own role and pay.

---

## Question 4: Abstraction (Student Notification Service)

### Output
```
Long SMS length: 240 characters

--- sendAll() ---
SMS to 0241234567: "Lectures resume on Monday." (cost: GHS 0.05)
SMS to 0551112222: "Dear student, the end of semes..." (cost: GHS 0.10)
FAILED: invalid recipient '12345' for SMS
Email to ama@st.ug.edu.gh: "Your assignment has been grade..." (cost: GHS 0.00)
FAILED: invalid recipient 'not-an-email' for Email
Push to tok_abc123xyz789: "New message on the student por..." (cost: GHS 0.00)
FAILED: invalid recipient 'tok_short' for Push
Total cost: GHS 0.15

--- scheduleAll() ---
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0551112222 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
Scheduled 3 notification(s)
```

### `new Notification(...)` in `main`
```
Bad.java:1: error: Notification is abstract; cannot be instantiated
public class Bad { public static void main(String[] a) { Notification n = new Notification("0241234567", "Hi"); } }
                                                                          ^
1 error
```
**Explanation:** `Notification` is `abstract`, so it is incomplete: it declares `getChannel()`, `isValidRecipient()` and `getCost()` without bodies. Java does not allow objects of an incomplete class to be created, because calling those methods would have nothing to run. You must create a concrete subclass such as `SmsNotification`, which implements all the abstract methods.

### Why is `Notification` an abstract class but `Schedulable` an interface?
`Notification` is a kind of thing: every notification has a recipient and a message (shared state), and shares the `send()` logic (shared code that is `final`). An abstract class can hold fields, a constructor and concrete methods, and a class can extend only one parent, so this fits. `Schedulable` is an ability that only some notifications have (SMS and Email, not Push). It has no state and is just a promise to provide `schedule()`. An interface can be added to any class, even unrelated ones, and a class can implement several interfaces, so `PushNotification` simply does not implement it.

---
AI tool statement

I used an AI tool (Claude, by Anthropic) to help produce the README text in this repository. 
