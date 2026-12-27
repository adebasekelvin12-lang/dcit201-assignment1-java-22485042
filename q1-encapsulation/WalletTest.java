// Name: Adebase Kelvin Awinsongya | Student ID: 22485042 | Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        // 1. Valid and invalid deposit
        System.out.println("Valid deposit (6000): " + wallet1.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + wallet1.deposit(-50.0));

        // 2. Withdrawal with wrong PIN
        System.out.println("Withdraw with wrong PIN: " + wallet1.withdraw(200.0, "9999"));

        // 3. Successful withdrawal
        System.out.println("Successful withdrawal (1500): " + wallet1.withdraw(1500.0, "1234"));

        // 4. Transfer between wallets
        System.out.println("Transfer to Kwame (1000): " + wallet1.transfer(wallet2, 1000.0, "1234"));

        // 5. Withdrawal larger than balance (Kwame only has 1000)
        System.out.println("Withdraw larger than balance (2000): " + wallet2.withdraw(2000.0, "4321"));

        // 6. Withdrawal breaking daily limit (Ama used 2500 today; 3000 more exceeds 5000)
        System.out.println("Withdraw breaking daily limit (3000): " + wallet1.withdraw(3000.0, "1234"));

        // 7. PIN change
        System.out.println("Change PIN (wrong old PIN): " + wallet1.changePin("0000", "5678"));
        System.out.println("Change PIN (valid): " + wallet1.changePin("1234", "5678"));

        // 8. Invalid phone number caught
        try {
            MoMoWallet badWallet = new MoMoWallet("Kofi Owusu", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        // Print both wallets at the end
        System.out.println("\n--- Final Wallet States ---");
        System.out.println(wallet1 + " | Transactions: " + wallet1.getTransactionCount());
        System.out.println(wallet2 + " | Transactions: " + wallet2.getTransactionCount());
    }
}