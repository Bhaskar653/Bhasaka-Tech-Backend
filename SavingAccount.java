class SavingsAccount extends BankAccount {

    private static final double minBalance = 1000;

    public SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance -= amount;
            System.out.println("Withdrawal successful...");
        } else {
            System.out.println("Cannot withdraw..Min balance ₹1000...");
        }
    }
}
