// Preventing the race: when the counter's methods are synchronized, two threads do not lose increments.
public class SyncCounter {

	static class Counter {
		private int value = 0;
		public synchronized void increment() { value++; }
		public synchronized int getValue() { return value; }
	}

	public static void main(String[] args)
			throws InterruptedException {
		Counter counter = new Counter();
		Runnable task = () -> {
			for (int i = 0; i < 100_000; i++) {
				counter.increment();
			}
		};
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println("Result: " + counter.getValue());   // Result: 200000
	}
}

/* Expected output:
Result: 200000
*/
