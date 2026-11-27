import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

// A CompletableFuture chain (supplyAsync, thenApply, thenCombine) and
// safe counting in a parallel stream with ConcurrentHashMap.merge.
public class CompletableFutureExample {
	public static void main(String[] args) throws Exception {
		CompletableFuture<Integer> cf = CompletableFuture
				.supplyAsync(() -> 6)
				.thenApply(x -> x * 7)              // 42
				.thenCombine(CompletableFuture
						.supplyAsync(() -> 8), Integer::sum);
		System.out.println(cf.get());           // 50

		Map<String, Integer> count =
				new ConcurrentHashMap<>();
		String[] k = {"apple", "pear", "apple"};
		Arrays.stream(k).parallel()
				.forEach(w -> count.merge(w, 1, Integer::sum));
		System.out.println(count);  // {apple=2, pear=1}
	}
}

/* Expected output:
50
{apple=2, pear=1}
*/
