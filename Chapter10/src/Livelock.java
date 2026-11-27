import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// Livelock and starvation: a fair lock keeps the order; a tryLock timeout and a random
// wait keep the threads from always backing off at the same moment (livelock).
public class Livelock {
	static final Lock lock = new ReentrantLock();
	static final Random rnd = new Random(42);
	static int done = 0;

	// Each thread acquires the lock and does 3 jobs; if it cannot, it waits a random time and tries again
	static void work() {
		try {
			int mine = 0;
			while (mine < 3) {
				if (lock.tryLock(50, TimeUnit.MILLISECONDS)) {
					// the work is inside try; unlock is in finally
					try {
						done++;
						mine++;
					} finally {
						lock.unlock();
					}
				} else {
					int ms;
					synchronized (rnd) { ms = rnd.nextInt(20); }
					Thread.sleep(ms); // random
				}
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	public static void main(String[] args) throws InterruptedException {
		Lock fair = new ReentrantLock(true);  // fair
		System.out.println("fair? " + ((ReentrantLock) fair).isFair());   // fair? true

		Thread t1 = new Thread(Livelock::work);
		Thread t2 = new Thread(Livelock::work);
		t1.start(); t2.start();
		t1.join(); t2.join();
		System.out.println("jobs done: " + done);   // jobs done: 6
	}
}

/* Expected output:
fair? true
jobs done: 6
*/
