// ThreadLocal: each thread sees its own copy of the variable; main never calls set,
// so it reads null.
public class ThreadLocalExample {
	static final ThreadLocal<String> value =
			new ThreadLocal<>();
	public static void main(String[] args)
			throws InterruptedException {
		Output.capture();   // which of the two threads writes first may vary
		Thread thread1 = new Thread(() -> {
			// first thread
			value.set("Value 1");
			System.out.println("thread1: " + value.get());
		});
		Thread thread2 = new Thread(() -> {
			// second thread
			value.set("Value 2");
			System.out.println("thread2: " + value.get());
		});
		thread1.start();
		thread2.start();
		thread1.join();
		thread2.join();
		Output.printSorted();
		System.out.println("main: " + value.get());
		// thread1: Value 1
		// thread2: Value 2
		// main: null
	}
}

/* Expected output:
thread1: Value 1
thread2: Value 2
main: null
*/
