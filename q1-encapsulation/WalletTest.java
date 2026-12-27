// Name: Benjamin Adjei-Duah Nelson | Student ID: <22490860> | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet w1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet w2 = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("Valid deposit (6000): " + w1.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + w1.deposit(-50.0));
        System.out.println("Withdraw wrong PIN: " + w1.withdraw(100.0, "0000"));
        System.out.println("Successful withdraw (1000): " + w1.withdraw(1000.0, "1234"));
        System.out.println("Transfer to w2 (500): " + w1.transfer(w2, 500.0, "1234"));
        System.out.println("Withdraw > balance (5000): " + w1.withdraw(5000.0, "1234"));
        System.out.println("Withdraw breaking daily limit (4000): " + w1.withdraw(4000.0, "1234"));
        System.out.println("Change PIN (wrong old): " + w1.changePin("9999", "5678"));
        System.out.println("Change PIN (valid): " + w1.changePin("1234", "5678"));

        try {
            new MoMoWallet("Bad User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println("\nFinal Wallets:");
        System.out.println(w1);
        System.out.println(w2);
        System.out.println("Ama transactions: " + w1.getTransactionCount());
        System.out.println("Kwame transactions: " + w2.getTransactionCount());
    }
}
