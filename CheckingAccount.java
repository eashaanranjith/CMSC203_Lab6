public class CheckingAccount extends BankAccount {
	// static constant for check clearing fee
	private static final double FEE = 0.15;

	// creates a CheckingAccount
	public CheckingAccount(String name, double amount) {
		super(name, amount);
		setAccountNumber(getAccountNumber() + "-10");
	}

	// Withdraw method that overrides the superclass method. Deducts amount plus a fee for clearing a check.
	@Override
	public boolean withdraw(double amount) {
		double totalAmount = amount + FEE;
		return super.withdraw(totalAmount);
	}
}
