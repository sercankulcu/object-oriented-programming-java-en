package encapsulation;

// BankAccount: hidden fields, read-only getters; the rules for
// deposit, withdrawal, interest and transfer are inside the class.
public class BankAccountExample {

	static class BankAccount {
		private int accountNumber;  // Account number
		private double balance;     // Account balance
		private String accountType; // "Checking" / "Savings"

		public BankAccount(int accountNumber,
				double balance, String accountType) {
			this.accountNumber = accountNumber;
			this.balance = balance;
			this.accountType = accountType;
		}

		public int getAccountNumber() {
			return accountNumber;
		}
		public double getBalance() {
			return balance;
		}
		public String getAccountType() {
			return accountType;
		}

		// Deposit
		public void deposit(double amount) {
			if (amount > 0) {
				balance += amount;
				System.out.println(amount
						+ " TL deposited. New balance: " + balance);
			} else {
				System.out.println("Invalid deposit amount.");
			}
		}

		// Withdrawal
		public void withdraw(double amount) {
			if (amount <= balance && amount > 0) {
				balance -= amount;
				System.out.println(amount
						+ " TL withdrawn. New balance: " + balance);
			} else if (amount > balance) {
				System.out.println("Insufficient balance.");
			} else {
				System.out.println("Invalid withdrawal amount.");
			}
		}

		// Add interest (savings accounts only)
		public void addInterest(double rate) {
			if (accountType.equals("Savings") && rate > 0) {
				double interest = balance * rate / 100;
				balance += interest;
				System.out.println("Adding interest: " + interest
						+ " TL. New balance: " + balance);
			} else if (!accountType.equals("Savings")) {
				System.out.println(
						"Interest applies only to savings accounts.");
			} else {
				System.out.println("Invalid interest rate.");
			}
		}

		// Transfer to another account
		public void transfer(BankAccount target,
							 double amount) {
			if (amount <= balance && amount > 0) {
				balance -= amount;
				target.deposit(amount);
				System.out.println(amount
						+ " TL transferred. New balance: " + balance);
			} else {
				System.out.println(
						"Insufficient balance or invalid amount.");
			}
		}
	}

	public static void main(String[] args) {
		// in main:
		BankAccount acc1 =
				new BankAccount(123456, 2000.0, "Savings");
		BankAccount acc2 =
				new BankAccount(789012, 1500.0, "Checking");
		acc1.deposit(500.0);        // 500.0 TL deposited. New balance: 2500.0
		acc2.withdraw(200.0);       // 200.0 TL withdrawn. New balance: 1300.0
		acc1.addInterest(5.0);      // Adding interest: 125.0 TL. New balance: 2625.0
		acc1.transfer(acc2, 300.0); // 300.0 TL deposited. New balance: 1600.0
									// 300.0 TL transferred. New balance: 2325.0
		System.out.println(acc1.getBalance());   // 2325.0
		System.out.println(acc2.getBalance());   // 1600.0
		System.out.println(acc1.getAccountNumber() + " " + acc1.getAccountType());  // 123456 Savings
	}
}

/* Expected output:
500.0 TL deposited. New balance: 2500.0
200.0 TL withdrawn. New balance: 1300.0
Adding interest: 125.0 TL. New balance: 2625.0
300.0 TL deposited. New balance: 1600.0
300.0 TL transferred. New balance: 2325.0
2325.0
1600.0
123456 Savings
*/
