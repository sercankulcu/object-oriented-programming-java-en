package objectsclasses;

// Integer cache (code tracing): 127 comes from the cache, 128 is a new
// object every time; unboxing null throws an error.
public class IntegerCache {
	public static void main(String[] args) {
		Integer a = 127, b = 127;
		Integer c = 128, d = 128;
		System.out.println(a == b);           // true
		System.out.println(c == d);           // false
		System.out.println(c.equals(d));      // true
		int t = c + d;
		System.out.println(t);                // 256
		Integer empty = null;
		try {
			int x = empty;
			System.out.println(x);
		} catch (NullPointerException e) {
			// Exception in thread "main" java.lang.NullPointerException
			System.out.println(e.getClass().getName());   // java.lang.NullPointerException
		}
	}
}

/* Expected output:
true
false
true
256
java.lang.NullPointerException
*/
