import java.util.concurrent.atomic.AtomicInteger;

// Atomic classes: incrementAndGet is a lock-free but atomic increment; compareAndSet
// changes the value only if it is the expected one.
public class AtomicCounter {
	public static void main(String[] args)
			throws InterruptedException {
		AtomicInteger counter = new AtomicInteger(0);
		Runnable r = () -> {
			for (int i = 0; i < 100_000; i++) {
				counter.incrementAndGet();   // atomic ++counter
			}
		};
		Thread a = new Thread(r), b = new Thread(r);
		a.start(); b.start();
		a.join(); b.join();
		System.out.println("Result: " + counter.get());   // Result: 200000
		boolean b1 = counter.compareAndSet(200000, 0);
		System.out.println(b1 + " " + counter.get());     // true 0
		boolean b2 = counter.compareAndSet(5, 10);
		System.out.println(b2 + " " + counter.get());     // false 0
	}
}

/* Expected output:
Result: 200000
true 0
false 0
*/
