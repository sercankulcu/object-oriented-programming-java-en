import java.lang.management.ManagementFactory;

// Preventing deadlock: both threads acquire the locks in the same order (a first, then b);
// no circular wait can form.
public class DeadlockPrevention {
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

	public static void main(String[] args)
			throws InterruptedException {
		Output.capture();   // which thread finishes first may vary: the lines are printed sorted
		Thread t1 = new Thread(() -> useBoth(a, b, "T1"));
		Thread t2 = new Thread(() -> useBoth(a, b, "T2"));
		t1.setDaemon(true);
		t2.setDaemon(true);
		t1.start();
		t2.start();
		Thread.sleep(500);
		Output.printSorted();
		String d = t1.getState() + " " + t2.getState();
		System.out.println(d);
		long[] k = ManagementFactory.getThreadMXBean()
				.findDeadlockedThreads();
		int n = (k == null) ? 0 : k.length;
		System.out.println("Deadlocked: " + n);
		// T1 finished
		// T2 finished
		// TERMINATED TERMINATED
		// Deadlocked: 0
	}
}

/* Expected output:
T1 finished
T2 finished
TERMINATED TERMINATED
Deadlocked: 0
*/
