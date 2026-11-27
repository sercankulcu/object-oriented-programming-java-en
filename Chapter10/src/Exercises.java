import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Exercises: summing an array in two halves with two threads;
// computing the squares of 1..5 in a pool and adding them up from the Futures.
public class Exercises {

	static long square(int n) {
		return (long) n * n;
	}

	public static void main(String[] args) throws Exception {
		// Exercise (1): array 1, 2, ..., 1000
		int[] array = new int[1000];
		for (int i = 0; i < array.length; i++) array[i] = i + 1;
		long[] part = new long[2];
		Thread left = new Thread(() -> {
			for (int i = 0; i < 500; i++) part[0] += array[i];
		});
		Thread right = new Thread(() -> {
			for (int i = 500; i < 1000; i++) part[1] += array[i];
		});
		left.start(); right.start();
		left.join(); right.join();
		System.out.println(part[0] + " + " + part[1] + " = " + (part[0] + part[1]));
		// 125250 + 375250 = 500500

		// Exercise (2)
		ExecutorService pool = Executors.newFixedThreadPool(3);
		List<Future<Long>> results = new ArrayList<>();
		for (int i = 1; i <= 5; i++) {
			int n = i;
			results.add(pool.submit(() -> square(n)));
		}
		long sum = 0;
		for (Future<Long> f : results) sum += f.get();
		pool.shutdown();
		System.out.println("Sum of squares: " + sum);   // Sum of squares: 55
	}
}

/* Expected output:
125250 + 375250 = 500500
Sum of squares: 55
*/
