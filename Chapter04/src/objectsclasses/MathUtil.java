package objectsclasses;

// static methods: called with the class name, without creating an
// object (MathUtil.add, Math.max, Math.sqrt).
public class MathUtil {
	// Static add method
	public static int add(int a, int b) {
		return a + b;
	}

	public static void main(String[] args) {
		int result = MathUtil.add(5, 3);
		System.out.println("Sum: " + result);   // Sum: 8
		System.out.println(Math.max(4, 9));     // 9
		System.out.println(Math.sqrt(16.0));    // 4.0
	}
}

/* Expected output:
Sum: 8
9
4.0
*/
