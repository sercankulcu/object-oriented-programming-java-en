// The synchronized block and the monitor: only one thread at a time holds the monitor of the same object,
// so shared++ in the critical section is not lost.
public class SynchronizedBlock {
	static final Object o = new Object();
	static int shared = 0;

	public static void main(String[] args) throws InterruptedException {
		synchronized (o) {
			// in this block we hold the monitor of o
			System.out.println("do we hold the monitor? " + Thread.holdsLock(o));   // do we hold the monitor? true
		}

		Runnable r = () -> {
			for (int i = 0; i < 50_000; i++) {
				synchronized (o) {   // acquire the monitor of o
					shared++;        // critical section
				}                    // the monitor is released
			}
		};
		// t1 and t2 run the same code
		Thread t1 = new Thread(r);
		Thread t2 = new Thread(r);
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println(shared);   // 100000
	}
}

/* Expected output:
do we hold the monitor? true
100000
*/
