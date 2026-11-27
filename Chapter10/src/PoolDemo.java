import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

// ExecutorService: a pool of two threads shares four tasks; a Callable returns a value,
// Future.get() waits for the result. shutdown + awaitTermination close the pool.
public class PoolDemo {
	static void task(int no) {
		String name = Thread.currentThread().getName();
		System.out.println("Task " + no + " -> " + name);
	}
	public static void main(String[] args) throws Exception {
		Output.capture();   // the order of the lines and which thread takes a task may vary
		ExecutorService pool = Executors.newFixedThreadPool(2);
		for (int i = 1; i <= 4; i++) {
			int no = i;
			pool.submit(() -> task(no));
		}
		// Callable: a task that returns a value
		Future<Integer> f = pool.submit(() -> 6 * 7);
		System.out.println("Callable result: " + f.get());
		pool.shutdown();   // accept no new tasks
		pool.awaitTermination(5, TimeUnit.SECONDS);
		// the thread number (1 or 2) may change on every run, so it is hidden with "?"
		Output.printSorted("pool-1-thread-\\d+", "pool-1-thread-?");
		System.out.println("Pool shut down");
		// Callable result: 42
		// Task 1 -> pool-1-thread-?
		// Task 2 -> pool-1-thread-?
		// Task 3 -> pool-1-thread-?
		// Task 4 -> pool-1-thread-?
		// Pool shut down
		// One run in the slides: Task 1 -> pool-1-thread-1, Task 2 -> pool-1-thread-2,
		// Task 3 -> pool-1-thread-2, Task 4 -> pool-1-thread-2.
	}
}

/* Expected output:
Callable result: 42
Task 1 -> pool-1-thread-?
Task 2 -> pool-1-thread-?
Task 3 -> pool-1-thread-?
Task 4 -> pool-1-thread-?
Pool shut down
*/
