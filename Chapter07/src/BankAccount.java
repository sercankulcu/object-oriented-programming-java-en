// The class under test: a bank account that throws exceptions on invalid operations.
public class BankAccount {
	private double balance;
	public BankAccount(double balance) {
		this.balance = balance;
	}
	public void deposit(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Invalid amount");
		}
		balance += amount;
	}
	public void withdraw(double amount) {
		if (amount > balance) {
			throw new IllegalStateException("Insufficient funds");
		}
		balance -= amount;
	}
	public double getBalance() {
		return balance;
	}

	public static void main(String[] args) {
		BankAccount acct = new BankAccount(100);
		acct.deposit(50);
		acct.withdraw(30);
		System.out.println(acct.getBalance());   // 120.0
		try {
			acct.withdraw(500);
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());    // Insufficient funds
		}
		try {
			acct.deposit(-10);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());    // Invalid amount
		}
	}
}

/* Expected output:
120.0
Insufficient funds
Invalid amount
*/
