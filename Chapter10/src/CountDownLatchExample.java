import java.util.concurrent.CountDownLatch;

// CountDownLatch: main waits with await() until the counter drops to zero (three events have happened).
public class CountDownLatchExample {
	public static void main(String[] args)
			throws Exception {
		Output.capture();   // the order of the events may vary: the lines are printed sorted
		int count = 3;
		CountDownLatch latch = new CountDownLatch(count);
		for (int i = 0; i < count; i++) {
			int no = i + 1;   // copy for the lambda
			new Thread(() -> {
				System.out.println(no + ": event happened");
				// count down when the event happens
				latch.countDown();
			}).start();
		}
		// wait for the threads to finish
		latch.await();
		Output.printSorted();
		System.out.println("All events completed!");
		// 1: event happened
		// 2: event happened
		// 3: event happened
		// All events completed!
		// (in the run shown in the slides the order was 1, 3, 2)
	}
}

/* Expected output:
1: event happened
2: event happened
3: event happened
All events completed!
*/
