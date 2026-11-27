// Observing thread states: NEW, TIMED_WAITING (sleep), WAITING (join),
// BLOCKED (waiting for a lock) and TERMINATED.
public class StateObservation {
	static final Object lock = new Object();

	static void pause(long ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	static void waitFor(Thread t) {
		try {
			t.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	public static void main(String[] args) {
		Thread sleeper = new Thread(() -> pause(1000));
		System.out.println("1) " + sleeper.getState());      // 1) NEW
		sleeper.start();
		pause(100);
		System.out.println("2) " + sleeper.getState());      // 2) TIMED_WAITING
		Thread waiter = new Thread(() -> waitFor(sleeper));
		waiter.start();
		pause(100);
		System.out.println("3) " + waiter.getState());       // 3) WAITING
		Thread blocked = new Thread(() -> {
			synchronized (lock) { }
		});
		synchronized (lock) {
			blocked.start();
			pause(100);
			System.out.println("4) " + blocked.getState());  // 4) BLOCKED
		}
		waitFor(waiter);
		System.out.println("5) " + sleeper.getState());      // 5) TERMINATED
		waitFor(blocked);
	}
}

/* Expected output:
1) NEW
2) TIMED_WAITING
3) WAITING
4) BLOCKED
5) TERMINATED
*/
