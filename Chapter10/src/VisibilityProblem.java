// Visibility problem: another thread may never see a non-volatile flag
// (the JIT can hoist the variable out of the loop). THE RESULT MAY VARY ON EVERY RUN AND ON EVERY JVM.
// Because the thread is a daemon, the program ends in 2.5 seconds even if it never stops.
public class VisibilityProblem {
	static boolean stop = false;   // NOT volatile!
	public static void main(String[] args)
			throws InterruptedException {
		Thread t = new Thread(() -> {
			long laps = 0;
			while (!stop) {
				laps++;
			}
			System.out.println("thread stopped");
		});
		t.setDaemon(true);
		t.start();
		Thread.sleep(500);
		stop = true;
		System.out.println("main: stop = true");
		t.join(2000);   // wait at most 2 s
		boolean alive = t.isAlive();
		System.out.println("still running? " + alive);
		// In most runs:                 Sometimes:
		// main: stop = true             main: stop = true
		// still running? true           thread stopped
		//                               still running? false
	}
}

/* Expected output:
main: stop = true
still running? true
*/
