// The single inheritance solution: a class that already extends a parent cannot extend Thread;
// it implements Runnable and keeps the Thread as a field.
public class SingleInheritance {

	static class Base {
		public void greet() {
			System.out.println("Hello from Base");
		}
	}

	static class Worker extends Base implements Runnable {
		private Thread thread;   // Thread as a field
		public void run() {
			String name = Thread.currentThread().getName();
			System.out.println("run(): " + name);
		}
		public void start() {
			thread = new Thread(this);
			thread.start();
		}
	}

	public static void main(String[] args) {
		Worker w = new Worker();
		w.greet();   // inherited from Base
		w.start();   // our own start()
		// Hello from Base
		// run(): Thread-0
	}
}

/* Expected output:
Hello from Base
run(): Thread-0
*/
