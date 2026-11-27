// Suspension: a flag and wait/notifyAll instead of suspend/resume; before every step the task
// checks whether it is paused and, if so, waits until resume() is called.
public class Suspension {

	static class Task implements Runnable {
		private boolean paused = false;
		public synchronized void pause() {
			paused = true;
		}
		public synchronized void resume() {
			paused = false;
			notifyAll();   // wake the waiter
		}
		public void run() {
			try {
				for (int i = 1; i <= 5; i++) {
					synchronized (this) {
						while (paused) wait();
					}
					System.out.println("step " + i);
					Thread.sleep(200);
				}
			} catch (InterruptedException e) { }
		}
	}

	public static void main(String[] args) throws InterruptedException {
		Task g = new Task();
		Thread t = new Thread(g);
		t.start();
		Thread.sleep(500);
		g.pause();
		System.out.println("main: paused");
		Thread.sleep(1000);
		System.out.println("main: resume");
		g.resume();
		t.join();
		// step 1
		// step 2
		// step 3
		// main: paused
		// main: resume
		// step 4
		// step 5
	}
}

/* Expected output:
step 1
step 2
step 3
main: paused
main: resume
step 4
step 5
*/
