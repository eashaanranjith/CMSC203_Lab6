public class SavingsAccount extends BankAccount
{
    private double rate = 0.025;
    private int savingsNumber = 0;
    private String accountNumber;

    // Creates a SavingsAccount
      SavingsAccount(String name, double amount)
    {
        super(name, amount);
        accountNumber = super.getAccountNumber() + "-" + savingsNumber;
    }

    // Copy constructor - creates another savings account for the same person
    public SavingsAccount(SavingsAccount oldAccount, double amount)
    {
        super(oldAccount, amount);
        savingsNumber = oldAccount.savingsNumber + 1;
        accountNumber = super.getAccountNumber() + "-" + savingsNumber;
    }

    // Posts one month's worth of interest to this account
    public void postInterest()
    {
        double monthlyInterest = getBalance() * (rate / 12);
        deposit(monthlyInterest);
    }

    // Overrides the getAccountNumber method
    @Override
    public String getAccountNumber()
    {
        return accountNumber;
    }
}
