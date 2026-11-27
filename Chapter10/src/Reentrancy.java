import java.util.concurrent.locks.ReentrantLock;

// Reentrancy: a thread that holds the lock can acquire it again; getHoldCount counts how many times
// it was acquired.
public class Reentrancy {
	static final ReentrantLock lock =
			new ReentrantLock();
	static void show(String where) {
		System.out.println(where + lock.getHoldCount());
	}
	static void outer() {
		lock.lock();
		try { show("outer(): "); inner(); }
		finally { lock.unlock(); }
	}
	static void inner() {
		lock.lock();   // enters without waiting
		try { show("inner(): "); }
		finally { lock.unlock(); }
	}
	public static void main(String[] args) {
		outer();
		show("main:    ");
		// outer(): 1
		// inner(): 2
		// main:    0
	}
}

/* Expected output:
outer(): 1
inner(): 2
main:    0
*/
