// The Runnable interface: a functional interface with a single method (run); implemented with a class or a lambda.
// The definition in the JDK (not rewritten here; it is ready in the java.lang package):
//     package java.lang;
//
//     public interface Runnable {
//         void run();
//     }
public class RunnableInterface {

	public static class MyRunnable implements Runnable {
		@Override
		public void run() {
			// The tasks the thread has to do
		}
	}

	public static void main(String[] args) throws InterruptedException {
		Thread t = new Thread(new MyRunnable());
		t.start();
		t.join();
		System.out.println("MyRunnable finished: " + t.getState());  // MyRunnable finished: TERMINATED

		Runnable r = () -> System.out.println("hello");
		r.run();                                                  // hello
		Thread t2 = new Thread(r);
		t2.start();                                               // hello
		t2.join();
	}
}

/* Expected output:
MyRunnable finished: TERMINATED
hello
hello
*/
