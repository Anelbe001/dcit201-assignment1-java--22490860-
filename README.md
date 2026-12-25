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
*(// Name: Benjamin Adjei-Duah Nelson | Student ID: <YOUR_STUDENT_ID> | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Class moved to Balme Library."));
        service.add(new SmsNotification("0551112222",
                "Reminder: Your DCIT 201 assignment is due soon. Please ensure you commit at least five times to your public GitHub repository, include a complete README.md, and upload the downloaded ZIP to Sakai."));
        service.add(new EmailNotification("student@ug.edu.gh", "Interim Assessment schedule published."));
        service.add(new EmailNotification("invalid-email", "This should fail."));
        service.add(new PushNotification("tok_abcdef12345", "New announcement on Sakai."));

        double total = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n%n", total);
        service.scheduleAll("2026-12-22 08:00");
    }
}
)*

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
