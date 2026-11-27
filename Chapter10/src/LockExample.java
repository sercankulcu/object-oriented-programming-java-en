import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// Explicit locking: a critical section with Lock; the lock is always released in finally.
public class LockExample {
	private final Lock lock = new ReentrantLock();
	private int counter = 0;
	public void run() {
		lock.lock();
		try {
			// critical section
			counter++;
		} finally {
			lock.unlock();
		}
	}
	public static void main(String[] args)
			throws InterruptedException {
		LockExample o = new LockExample();
		Runnable r = () -> {
			for (int i = 0; i < 100_000; i++) o.run();
		};
		Thread a = new Thread(r), b = new Thread(r);
		a.start(); b.start();
		a.join(); b.join();
		System.out.println("Result: " + o.counter);   // Result: 200000
	}
}

/* Expected output:
Result: 200000
*/
