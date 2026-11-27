// Stopping with a flag: when a volatile flag is raised the thread leaves its loop.
public class FlagStop {

	static class Worker extends Thread {
		private volatile boolean flag = false;
		public void finish() { flag = true; }
		public void run() {
			while (!flag) {
				System.out.println("working...");
				try { Thread.sleep(100); }
				catch (InterruptedException e) { return; }
			}
			System.out.println("flag seen, finishing");
		}
	}

	public static void main(String[] args)
			throws InterruptedException {
		Worker w = new Worker();
		w.start();
		Thread.sleep(350);
		w.finish();   // raise the flag
		w.join();     // wait for it to finish
		System.out.println("main: worker stopped");
		// working...
		// working...
		// working...
		// working...
		// flag seen, finishing
		// main: worker stopped
	}
}

/* Expected output:
working...
working...
working...
working...
flag seen, finishing
main: worker stopped
*/
