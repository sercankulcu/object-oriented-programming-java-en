package objectsclasses;

import java.util.ArrayList;

// Wrapper pitfalls: boxing in collections, == comparison because of the
// -128..127 cache, and unboxing null.
public class Pitfalls {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(5);                  // autoboxing: 5 -> Integer
		int first = list.get(0);      // unboxing: Integer -> int
		System.out.println(first + 1);        // 6
		Integer a = 127, b = 127;
		Integer c = 128, d = 128;
		System.out.println(a == b);           // true
		System.out.println(c == d);           // false
		System.out.println(c.equals(d));      // true
		Integer empty = null;
		try {
			int x = empty;                // NullPointerException
			System.out.println(x);
		} catch (NullPointerException e) {
			// java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because "<local7>" is null
			System.out.println(e);
		}
	}
}

/* Expected output:
6
true
false
true
java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because "<local7>" is null
*/
