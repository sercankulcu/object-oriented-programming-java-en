import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// tryLock(): if the lock cannot be acquired at once it returns false without waiting; the timed
// version waits at most the given time.
public class TryLockExample {
	static final Lock lock = new ReentrantLock();

	static void work()
			throws InterruptedException {
		if (lock.tryLock()) {
			// acquired
			try { System.out.println("1: acquired"); }
			finally { lock.unlock(); }
		} else {
			// not acquired, do something else
			System.out.println("1: not acquired");
		}
		if (lock.tryLock(3, TimeUnit.SECONDS)) {
			try { System.out.println("2: acquired"); }
			finally { lock.unlock(); }
		} else {
			// not acquired within 3 seconds
			System.out.println("2: not acquired");
		}
	}

	public static void main(String[] args) throws InterruptedException {
		lock.lock();   // main holds the lock
		Thread t = new Thread(() -> {
			try { work(); }
			catch (InterruptedException e) { }
		});
		t.start();
		Thread.sleep(1000);
		System.out.println("main: releasing the lock");
		lock.unlock();
		t.join();
		// 1: not acquired
		// main: releasing the lock
		// 2: acquired
	}
}

/* Expected output:
1: not acquired
main: releasing the lock
2: acquired
*/
