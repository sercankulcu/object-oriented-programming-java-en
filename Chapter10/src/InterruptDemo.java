// Interrupt: a thread in sleep() gets an InterruptedException when it is interrupted
// and leaves its loop.
public class InterruptDemo {
	public static void main(String[] args)
			throws InterruptedException {
		Thread worker = new Thread(() -> {
			try {
				while (!Thread.interrupted()) {
					// the thread's work
					System.out.println("working...");
					Thread.sleep(400);
				}
			} catch (InterruptedException e) {
				System.out.println("Thread cancelled!");
			}
		});
		worker.start();
		Thread.sleep(1000);
		worker.interrupt();   // interrupt it in sleep()
		worker.join();
		System.out.println("main: done");
		// working...
		// working...
		// working...
		// Thread cancelled!
		// main: done

		interruptTrace();
	}

	// Interrupt: code trace
	static void interruptTrace() throws InterruptedException {
		Thread worker = new Thread(() -> {
			try {
				while (!Thread.interrupted()) {
					System.out.println("working...");
					Thread.sleep(400);
				}
			} catch (InterruptedException e) {
				System.out.println("cancelled!");
			}
		});
		worker.start();
		Thread.sleep(1000);
		worker.interrupt();   // worker is in sleep()
		worker.join();
		System.out.println("main: done");
		// working...
		// working...
		// working...
		// cancelled!
		// main: done
	}
}

/* Expected output:
working...
working...
working...
Thread cancelled!
main: done
working...
working...
working...
cancelled!
main: done
*/
