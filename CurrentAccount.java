class CurrentAccount extends BankAccount {

    private static final double OverDraft_Limit = 10000;

    public CurrentAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance + OverDraft_Limit >= amount) {
            balance -= amount;
            System.out.println("Withdrawal successful......");
        } else {
            System.out.println("Overdraft limit is exceeded........!");
        }
    }
}
