// Error examples: StackOverflowError, OutOfMemoryError and assert.
// assert is off by default (no -ea); the enabled form (-ea) is shown in the AssertEnabled class.
public class ErrorExamples {

	static void recurse() {
		recurse();          // no stopping condition
	}

	public static void main(String[] args) {
		try {
			recurse();
		} catch (StackOverflowError e) {
			System.out.println("SOE -> " + e);   // SOE -> java.lang.StackOverflowError
		}
		try {
			long[] arr = new long[Integer.MAX_VALUE];
		} catch (OutOfMemoryError e) {
			System.out.println("OOM -> " + e);   // OOM -> java.lang.OutOfMemoryError: Requested array size exceeds VM limit
		}
		int age = -5;
		assert age >= 0 : "Negative age: " + age;
		System.out.println("assert passed");      // assert passed (without -ea)

		// If it were run with java -ea: AssertionError: Negative age: -5
		ErrorExamples.class.getClassLoader()
			.setClassAssertionStatus("AssertEnabled", true);   // before the class is loaded
		try {
			AssertEnabled.check(age);
		} catch (AssertionError e) {
			System.out.println(e);               // java.lang.AssertionError: Negative age: -5
		}
	}
}

// To turn assert on for this class only and show the second output you would get with -ea.
// It must be a top-level class: a nested class gets its assert status from the outer class.
class AssertEnabled {
	static void check(int age) {
		assert age >= 0 : "Negative age: " + age;
		System.out.println("assert passed");
	}
}

/* Expected output:
SOE -> java.lang.StackOverflowError
OOM -> java.lang.OutOfMemoryError: Requested array size exceeds VM limit
assert passed
java.lang.AssertionError: Negative age: -5
*/
