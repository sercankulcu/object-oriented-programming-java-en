// Background (daemon) thread: the JVM exits when only daemon threads are left.
// clock prints a tick every 300 ms; main ends after 1 second.
public class DaemonDemo {
	public static void main(String[] args)
			throws InterruptedException {
		Thread clock = new Thread(() -> {
			int s = 0;
			while (true) {
				System.out.println("tick " + s++);
				try {
					Thread.sleep(300);
				} catch (InterruptedException e) {
					return;
				}
			}
		});
		clock.setDaemon(true);   // BEFORE start()
		clock.start();
		Thread.sleep(1000);
		System.out.println("main finished, the JVM is shutting down");
		// tick 0
		// tick 1
		// tick 2
		// tick 3
		// main finished, the JVM is shutting down

		// Added: interrupt the clock and wait for it to finish (the output does not change; the program would end even if it were not a daemon)
		clock.interrupt();
		clock.join();
	}
}

/* Expected output:
tick 0
tick 1
tick 2
tick 3
main finished, the JVM is shutting down
*/
