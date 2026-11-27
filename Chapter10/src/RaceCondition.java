// Race condition: two threads increment the same counter without a lock; because counter++ is not atomic
// increments are lost. THE RESULT MAY VARY ON EVERY RUN (deliberately in this example).
public class RaceCondition {
	static int counter = 0;   // shared data

	// counter++ takes three steps on the processor:
	static void incrementStepByStep() {
		int reg = counter;      // 1) read
		reg = reg + 1;          // 2) add 1
		counter = reg;          // 3) write
	}

	public static void main(String[] args)
			throws InterruptedException {
		Runnable inc = () -> {
			for (int i = 0; i < 100_000; i++) {
				counter++;   // read, add 1, write: NOT atomic
			}
		};
		Thread t1 = new Thread(inc);
		Thread t2 = new Thread(inc);
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println("Expected: 200000");     // Expected: 200000
		System.out.println("Actual  : " + counter); // Actual  : 138001  (varies: 135352, 136776, ...)

		// With a single thread the three steps work without a problem
		counter = 0;
		for (int i = 0; i < 5; i++)
			incrementStepByStep();
		System.out.println("Single thread: " + counter);   // Single thread: 5
	}
}

/* Note: the output of this program varies on every run (time measurement, random number or
   thread order); the block below is a sample run. */
/* Expected output:
Expected: 200000
Actual  : 154432
Single thread: 5
*/
