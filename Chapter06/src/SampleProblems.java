// Sample problems: the order of finally and return, choosing a catch (NumberFormatException
// is an IllegalArgumentException), propagation and catching exceptions inside a loop.
public class SampleProblems {

	// Sample Problems 1
	static int f() {
		try {
			System.out.print("A");
			int x = 5 / 0;
			System.out.print("B");
			return 1;
		} catch (ArithmeticException e) {
			System.out.print("C");
			return 2;
		} finally {
			System.out.print("D");
		}
	}

	// Sample Problems 2
	static void a() {
		System.out.print("a1 ");
		b();
		System.out.print("a2 ");
	}
	static void b() {
		System.out.print("b1 ");
		throw new IllegalStateException("!");
	}

	public static void main(String[] args) {
		System.out.println(" " + f());   // ACD 2

		try {
			String s = "12a";
			int n = Integer.parseInt(s);
			System.out.println("Number: " + n);
		} catch (IllegalArgumentException e) {
			System.out.println("IAE");          // IAE
		} catch (Exception e) {
			System.out.println("Exception");
		}

		try {
			a();
			System.out.print("m ");
		} catch (IllegalStateException e) {
			System.out.print("caught" + e.getMessage());
		} finally {
			System.out.println(" end");          // a1 b1 caught! end
		}

		// Sample Problems 3
		int[] d = {4, 0, 2};
		int sum = 0;
		for (int i = 0; i <= d.length; i++) {
			try {
				sum += 12 / d[i];
			} catch (ArithmeticException e) {
				sum += 100;
			} catch (ArrayIndexOutOfBoundsException e) {
				sum += 1000;
			}
		}
		System.out.println(sum);   // 1109

		// finally runs but the exception still goes up; here the outer try catches it
		try {
			try {
				throw new RuntimeException("X");
			} finally {
				System.out.println("F");   // F
			}
		} catch (RuntimeException e) {
			System.out.println(e);         // java.lang.RuntimeException: X
		}
	}
}

/* Expected output:
ACD 2
IAE
a1 b1 caught! end
1109
F
java.lang.RuntimeException: X
*/
