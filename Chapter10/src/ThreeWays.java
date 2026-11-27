// Three ways to create a thread: a Runnable class, a Thread subclass, a lambda.
public class ThreeWays {
	static class Task implements Runnable {      // 1)
		public void run() {
			System.out.println("1) Runnable class");
		}
	}
	static class MyThread extends Thread {       // 2)
		public void run() {
			System.out.println("2) Thread subclass");
		}
	}
	public static void main(String[] args)
			throws InterruptedException {
		Thread t1 = new Thread(new Task());
		Thread t2 = new MyThread();
		// 3) Lambda (Java 8+)
		Thread t3 = new Thread(
				() -> System.out.println("3) Lambda"));
		t1.start(); t1.join();     // 1) Runnable class
		t2.start(); t2.join();     // 2) Thread subclass
		t3.start(); t3.join();     // 3) Lambda
	}
}

/* Expected output:
1) Runnable class
2) Thread subclass
3) Lambda
*/
