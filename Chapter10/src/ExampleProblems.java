// Example problems: ordering with join, run() not changing the state, an unsynchronized
// Account class and two threads that acquire locks in opposite orders.
public class ExampleProblems {

	// Problem: deposit is not synchronized; if two threads deposit at the same time, money can be lost
	static class Account {
		private int balance = 0;
		void deposit(int m) { balance += m; }
		int getBalance() { return balance; }
	}

	// Code that can deadlock (not run):
	// T1                    // T2
	// synchronized (a) {       synchronized (b) {
	//   synchronized (b) { }     synchronized (a) { }
	// }                        }

	public static void main(String[] args) throws InterruptedException {
		// Example Problems (1)
		Thread t = new Thread(() -> System.out.print("B"));
		System.out.print("A");
		t.start();
		t.join();
		System.out.print("C");
		System.out.println();                    // ABC

		Thread t2 = new Thread(() -> System.out.print("X"));
		System.out.print(t2.getState() + " ");
		t2.run();
		System.out.print(" " + t2.getState());
		System.out.println();                    // NEW X NEW

		// Example Problems (2): works correctly with a single thread
		Account a = new Account();
		a.deposit(100);
		a.deposit(50);
		System.out.println(a.getBalance());      // 150
	}
}

/* Expected output:
ABC
NEW X NEW
150
*/
