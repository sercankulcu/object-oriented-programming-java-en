package objectsclasses;

// Access modifiers: a private field is read and changed from outside
// only through public get/set methods.
public class AccessModifiers {

	static class BankAccount {
		private double accountBalance;   // hidden field
		public double getAccountBalance() {
			return accountBalance;
		}
		public void setAccountBalance(double b) {
			if (b >= 0) accountBalance = b;  // reject invalid values
		}
	}

	public static void main(String[] args) {
		BankAccount account = new BankAccount();
		// in another class:
		// account.accountBalance = -500;
		// compile error: accountBalance has private access in BankAccount
		account.setAccountBalance(1000);
		account.setAccountBalance(-500);                   // rejected
		System.out.println(account.getAccountBalance());   // 1000.0
	}
}

/* Expected output:
1000.0
*/
