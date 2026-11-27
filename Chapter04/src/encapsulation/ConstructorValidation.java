package encapsulation;

// The constructor validates too: with an invalid initial value the object
// is never created; the constructor throws IllegalArgumentException.
public class ConstructorValidation {

	static class BankAccount {
		private int accountNumber;
		private double balance;
		private String accountType;

		public BankAccount(int accountNumber,
				double balance, String accountType) {
			if (balance < 0)
				throw new IllegalArgumentException(
						"Initial balance cannot be negative");
			if (!accountType.equals("Savings")
					&& !accountType.equals("Checking"))
				throw new IllegalArgumentException(
						"Unknown account type: " + accountType);
			this.accountNumber = accountNumber;
			this.balance = balance;
			this.accountType = accountType;
		}

		@Override public String toString() {
			return accountNumber + " " + balance + " " + accountType;
		}
	}

	static class Temperature {
		private final double kelvin;
		public Temperature(double kelvin) {
			if (kelvin < 0)
				throw new IllegalArgumentException(
						"Kelvin cannot be negative");
			this.kelvin = kelvin;
		}
		public double getKelvin() { return kelvin; }
	}

	public static void main(String[] args) {
		System.out.println(new BankAccount(1, 100.0, "Savings"));   // 1 100.0 Savings
		try {
			new BankAccount(2, -5.0, "Savings");
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());   // Initial balance cannot be negative
		}
		try {
			new BankAccount(3, 50.0, "Credit");
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());   // Unknown account type: Credit
		}

		// Code tracing, in main:
		Temperature a = new Temperature(300);
		Temperature b = null;
		try {
			b = new Temperature(-5);
		} catch (IllegalArgumentException e) {
			System.out.println("Rejected: "
					+ e.getMessage());               // Rejected: Kelvin cannot be negative
		}
		System.out.println(a.getKelvin() + " " + b);  // 300.0 null
	}
}

/* Expected output:
1 100.0 Savings
Initial balance cannot be negative
Unknown account type: Credit
Rejected: Kelvin cannot be negative
300.0 null
*/
