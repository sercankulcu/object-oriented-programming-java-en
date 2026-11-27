import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// Release the lock in a finally block: the lock is released even if an exception occurs. Without finally the lock
// stays held; releasing a lock that was never acquired throws IllegalMonitorStateException.
public class LockFinally {

	public static void run() {
		Lock lock = new ReentrantLock();   // in the slides: Lock lock = ...;
		lock.lock();
		try {
			// access to the guarded resource
			System.out.println("in the critical section");
		} finally {
			lock.unlock();
		}
	}

	static void doWork() {
		throw new IllegalStateException("operation failed");
	}

	public static void main(String[] args) {
		run();                                              // in the critical section

		// WRONG: unlock is not in finally
		ReentrantLock lock = new ReentrantLock();
		try {
			lock.lock();
			doWork();        // if an exception is thrown...
			lock.unlock();   // ...this line is never reached
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());             // operation failed
		}
		System.out.println("is the lock still held? " + lock.isLocked());   // is the lock still held? true

		// Releasing a lock that was never acquired
		try {
			Lock lock2 = new ReentrantLock();
			lock2.unlock();   // a lock that was never acquired
		} catch (IllegalMonitorStateException e) {
			System.out.println(e.getClass().getName());     // java.lang.IllegalMonitorStateException
		}
	}
}

/* Expected output:
in the critical section
operation failed
is the lock still held? true
java.lang.IllegalMonitorStateException
*/
