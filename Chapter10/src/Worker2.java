// Extending the Thread class: run() is overridden and the object itself is started with start().
public class Worker2 extends Thread {
	// The tasks of the thread are defined here
	public void run() {
		String name = getName();   // inherited from Thread
		System.out.println("Worker running: " + name);
	}
	public static void main(String[] args) {
		// Creating and starting the thread
		Worker2 w = new Worker2();
		w.start();
		System.out.println("main goes on");
		// main goes on
		// Worker running: Thread-0
		// Note: in practice this is always the order but it is not guaranteed (two separate threads print).
	}
}

/* Expected output:
main goes on
Worker running: Thread-0
*/
