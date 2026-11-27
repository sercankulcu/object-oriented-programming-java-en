import java.util.concurrent.atomic.AtomicInteger;

// compareAndSet trace: the logic of incrementAndGet; read the old value, compute the new one,
// write it if nobody got in between, and try again if somebody did.
public class CasTrace {
	AtomicInteger counter = new AtomicInteger(5);

	int increment() {              // the logic of incrementAndGet
		while (true) {
			int old = counter.get();
			int next = old + 1;
			if (counter.compareAndSet(old, next))
				return next;
			// failed: somebody got in between, try again
		}
	}

	public static void main(String[] args) throws InterruptedException {
		CasTrace c = new CasTrace();
		System.out.println(c.increment());   // 6
		System.out.println(c.increment());   // 7

		Runnable r = () -> {
			for (int i = 0; i < 100_000; i++) c.increment();
		};
		Thread a = new Thread(r), b = new Thread(r);
		a.start(); b.start();
		a.join(); b.join();
		System.out.println(c.counter.get());   // 200007
	}
}

/* Expected output:
6
7
200007
*/
