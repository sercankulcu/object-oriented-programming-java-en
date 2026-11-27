import java.util.ArrayList;
import java.util.List;

// Memory leak: arrays added to the cache are never removed, the heap fills up in the end.
// On the slide the loop is endless and ends with OutOfMemoryError; here it stops after 120 requests.
public class Leak {
	static List<byte[]> cache = new ArrayList<>();

	static void handle(int id) {
		byte[] data = new byte[1024 * 1024];  // 1 MB
		cache.add(data);                      // never removed!
	}

	public static void main(String[] args) {
		for (int i = 1; i <= 120; i++) {     // on the slide: for (int i = 1; ; i++)
			handle(i);
			if (i % 20 == 0) {
				System.out.println(i + " requests handled");   // 20 requests handled ... 120 requests handled
			}
		}
		System.out.println(cache.size() + " MB are held in the cache");   // 120 MB are held in the cache
		// If the loop went on: Exception in thread "main" java.lang.OutOfMemoryError: Java heap space
		// For a heap dump: java -XX:+HeapDumpOnOutOfMemoryError Leak
		//                  or jps, then jcmd <pid> GC.heap_dump heap.hprof
		cache.clear();
	}
}

/* Expected output:
20 requests handled
40 requests handled
60 requests handled
80 requests handled
100 requests handled
120 requests handled
120 MB are held in the cache
*/
