package encapsulation;

// Writing the contract with Javadoc: the @param, @return and @throws
// tags document the precondition, the postcondition and the error.
public class JavadocContract {

	static class Account {
		private double balance;

		Account(double balance) {
			this.balance = balance;
		}

		/**
		 * Withdraws money from the account.
		 * @param amount sum to withdraw; {@code 0 < amount <= balance}
		 * @return the balance after the call (old balance - amount)
		 * @throws IllegalArgumentException if amount is out of range
		 */
		public double withdraw(double amount) {
			if (amount <= 0 || amount > balance)
				throw new IllegalArgumentException("Invalid amount: " + amount);
			balance -= amount;
			return balance;
		}
	}

	public static void main(String[] args) {
		Account a = new Account(1000.0);
		System.out.println(a.withdraw(300.0));      // 700.0
		try {
			a.withdraw(5000.0);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());     // Invalid amount: 5000.0
		}
	}
}

/* Expected output:
700.0
Invalid amount: 5000.0
*/
