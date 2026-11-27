import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Thread pool and Future trace: two threads take three tasks; the third task waits in the queue
// until a thread is free. get() waits until the result is ready.
public class FutureTrace {
	static int job(int ms, int d) throws Exception {
		Thread.sleep(ms);   // instead of a long job
		return d;
	}
	public static void main(String[] args) throws Exception {
		// in main:
		ExecutorService pool = Executors.newFixedThreadPool(2);
		Future<Integer> f1 = pool.submit(() -> job(300, 10));
		Future<Integer> f2 = pool.submit(() -> job(100, 20));
		Future<Integer> f3 = pool.submit(() -> job(100, 30));
		System.out.println(f1.isDone() + " " + f3.isDone());   // false false
		int total = f1.get() + f2.get() + f3.get();
		System.out.println("total = " + total);                // total = 60
		System.out.println(f2.isDone() + " " + f3.isDone());   // true true
		pool.shutdown();
	}
}

/* Expected output:
false false
total = 60
true true
*/
