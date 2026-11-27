import java.lang.management.ManagementFactory;

// Deadlock: T1 takes a first, T2 takes b first; then each waits for the other's lock.
// The threads are daemons, so the program ends even though they stay stuck.
public class Deadlock {
	static final Object a = new Object(), b = new Object();

	static void pause(long ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	static void useBoth(Object x, Object y, String name) {
		synchronized (x) {        // 1st lock
			pause(100);
			synchronized (y) {    // 2nd lock
				System.out.println(name + " finished");
			}
		}
	}

	// Deadlock: code trace. The threads are not daemons: if it is called the program NEVER ends,
	// so it is not called from main.
	static void deadlockTrace() {
		new Thread(() -> useBoth(a, b, "T1")).start();
		new Thread(() -> useBoth(b, a, "T2")).start();
	}

	public static void main(String[] args)
			throws InterruptedException {
		Thread t1 = new Thread(() -> useBoth(a, b, "T1"));
		Thread t2 = new Thread(() -> useBoth(b, a, "T2"));
		t1.setDaemon(true);
		t2.setDaemon(true);
		t1.start();
		t2.start();
		Thread.sleep(500);
		String d = t1.getState() + " " + t2.getState();
		System.out.println(d);                         // BLOCKED BLOCKED
		long[] k = ManagementFactory.getThreadMXBean()
				.findDeadlockedThreads();
		int n = (k == null) ? 0 : k.length;
		System.out.println("Deadlocked: " + n);        // Deadlocked: 2
	}
}

/* Expected output:
BLOCKED BLOCKED
Deadlocked: 2
*/
