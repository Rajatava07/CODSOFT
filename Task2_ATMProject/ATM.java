public class ATM {
    private BankAccount userAccount;

    public ATM(BankAccount account) {
        this.userAccount = account;
    }

    public void checkBalance() {
        System.out.printf("\n[STATUS] Current Balance: $%.2f\n", userAccount.getBalance());
    }

    public void deposit(double amount) {
        if (amount > 0) {
            userAccount.addFunds(amount);
            System.out.printf("\n[SUCCESS] Successfully deposited $%.2f.\n", amount);
            checkBalance();
        } else {
            System.out.println("\n[ERROR] Deposit amount must be greater than zero.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("\n[ERROR] Withdrawal amount must be greater than zero.");
            return;
        }

        if (amount > userAccount.getBalance()) {
            System.out.println("\n[ERROR] Transaction Failed: Insufficient balance.");
        } else {
            userAccount.deductFunds(amount);
            System.out.printf("\n[SUCCESS] Successfully withdrew $%.2f.\n", amount);
            checkBalance();
        }
    }
}