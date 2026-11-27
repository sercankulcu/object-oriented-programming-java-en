// Two threads run the same task; the way their lines interleave
// may differ on every run. main waits for both with join.
public class TwoThreads {
	static void task() {
		String name = Thread.currentThread().getName();
		for (int i = 1; i <= 2; i++) {
			System.out.println(name + ": step " + i);
		}
	}
	public static void main(String[] args)
			throws InterruptedException {
		Output.capture();   // the lines of the threads are captured and printed sorted
		Thread a = new Thread(() -> task(), "A");
		Thread b = new Thread(() -> task(), "B");
		a.start();
		b.start();
		a.join();
		b.join();
		Output.printSorted();
		System.out.println("main: done");
		// A: step 1
		// A: step 2
		// B: step 1
		// B: step 2
		// main: done
		// An order in the slides: A: step 1, B: step 1, A: step 2, B: step 2.
		// The real order depends on timing, so the lines are printed sorted here.
	}
}

/* Expected output:
A: step 1
A: step 2
B: step 1
B: step 2
main: done
*/
