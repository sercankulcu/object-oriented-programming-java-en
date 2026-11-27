package objectsclasses;

// static counter: accountCount is the single field shared by all
// objects; every constructor call increments it.
public class StaticCounter {

	static class BankAccount {
		private String owner;
		private static int accountCount = 0;

		public BankAccount(String owner) {
			this.owner = owner;
			accountCount++;
		}

		public static int getAccountCount() {
			return accountCount;
		}

		public static void main(String[] args) {
			BankAccount a1 = new BankAccount("Ali");
			BankAccount a2 = new BankAccount("Ayşe");
			BankAccount a3 = new BankAccount("Can");
			System.out.println(a2.owner);   // Ayşe
			int count = BankAccount.getAccountCount();
			System.out.println(count);      // 3
			System.out.println(a1.owner + " " + a3.owner);  // Ali Can
		}
	}

	public static void main(String[] args) {
		BankAccount.main(args);
	}
}

/* Expected output:
Ayşe
3
Ali Can
*/
