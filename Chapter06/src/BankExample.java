// Bank example trace: if the balance is insufficient, withdraw throws
// LowBalanceException; the next withdrawal is never tried.
public class BankExample {

	static class Account {
		private double balance;
		Account(double balance) { this.balance = balance; }
		public void withdraw(double amount)
				throws LowBalanceException {
			if (amount > balance) {
				throw new LowBalanceException(
					"Insufficient funds", amount - balance);
			}
			balance -= amount;
			System.out.println("Balance: " + balance);
		}
	}

	public static void main(String[] args) {
		Account acct = new Account(100);
		try {
			acct.withdraw(30);   // Balance: 70.0
			acct.withdraw(90);
			acct.withdraw(10);
		} catch (LowBalanceException e) {
			System.out.println(e.getMessage()
				+ ", deficit: " + e.getDeficit());   // Insufficient funds, deficit: 20.0
		}
	}
}

/* Expected output:
Balance: 70.0
Insufficient funds, deficit: 20.0
*/
