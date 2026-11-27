// The difference between start() and run(): if run() is called directly, main runs the code,
// while start() creates a new thread.
public class StartVsRun {
	public static void main(String[] args)
			throws InterruptedException {
		Thread t = new Thread(() -> {
			String name = Thread.currentThread().getName();
			System.out.println("inside run(): " + name);
		});
		t.run();     // WRONG: main runs it
		t.start();   // RIGHT: a new thread
		t.join();
		// inside run(): main
		// inside run(): Thread-0
	}
}

/* Expected output:
inside run(): main
inside run(): Thread-0
*/
