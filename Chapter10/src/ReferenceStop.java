// Stopping with a reference: the thread runs as long as its own reference stays in the field;
// when finish() sets the field to null the loop ends.
public class ReferenceStop {

	static class Worker implements Runnable {
		private volatile Thread thread;
		public void start() {
			thread = new Thread(this);
			thread.start();
		}
		public void finish() { thread = null; }
		public void run() {
			Thread me = Thread.currentThread();
			while (thread == me) {   // ... work ...
			}
			System.out.println("run() finished");
		}
	}

	public static void main(String[] args) throws Exception {
		Worker w = new Worker();
		w.start();
		Thread.sleep(200);
		w.finish();
		Thread.sleep(200);
		System.out.println("main: done");
		// run() finished
		// main: done
	}
}

/* Expected output:
run() finished
main: done
*/
