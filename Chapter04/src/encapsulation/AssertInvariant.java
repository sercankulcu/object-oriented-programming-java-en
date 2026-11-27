package encapsulation;

// Checking an invariant with assert: assert works only with java -ea;
// without -ea no error is seen and the program prints "done".
public class AssertInvariant {

	static class Counter {
		private int value;   // invariant: 0 <= value <= 9
		void increment() {
			value = value + 1;   // bug: 10 after 9
			assert value >= 0 && value <= 9 : "value=" + value;
		}
	}

	public static void main(String[] args) {
		// in main:
		Counter s = new Counter();
		try {
			for (int i = 0; i < 10; i++) s.increment();
			System.out.println("done");          // done (without -ea)
		} catch (AssertionError e) {
			// with -ea: Exception in thread "main" java.lang.AssertionError: value=10
			System.out.println(e);
		}
	}
}

/* Expected output:
done
*/
