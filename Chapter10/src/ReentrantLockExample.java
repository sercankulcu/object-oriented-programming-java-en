import java.util.concurrent.locks.ReentrantLock;

// ReentrantLock: two nested locks, each released in its own finally block; the fair lock option.
public class ReentrantLockExample {
	public static void main(String[] args) {
		ReentrantLock lock1 = new ReentrantLock();
		// true: a fair lock
		ReentrantLock lock2 = new ReentrantLock(true);
		// ...
		lock1.lock();
		try {
			// access to the critical section
			lock2.lock();
			try {
				// access to the nested critical section
				System.out.println("both locks acquired");   // both locks acquired
			} finally {  lock2.unlock();  }
		} finally {  lock1.unlock();  }
		System.out.println("fair? " + lock2.isFair());   // fair? true
	}
}

/* Expected output:
both locks acquired
fair? true
*/
