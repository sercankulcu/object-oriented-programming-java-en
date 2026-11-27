// Starting a thread: a class that implements Runnable is given to a Thread object and start() is called.
// main goes on without waiting for the new thread.
public class Worker implements Runnable {
	// The tasks of the thread are defined here
	public void run() {
		String name = Thread.currentThread().getName();
		System.out.println("Worker running: " + name);
	}
	public static void main(String[] args) {
		// Starting the thread
		Worker w = new Worker();
		Thread t = new Thread(w);
		t.start();
		System.out.println("main goes on");
		// main goes on
		// Worker running: Thread-0
		// Note: the two lines come from different threads; main has already printed by the time
		// the new thread starts, so in practice this is always the order (it is not guaranteed).
	}
}

/* Expected output:
main goes on
Worker running: Thread-0
*/
