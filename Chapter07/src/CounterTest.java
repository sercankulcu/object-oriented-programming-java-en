import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// Sample problem 4: the tests share a static counter; the result depends on the run order.
// Whichever test runs first, the second one fails (on purpose).
class CounterTest {
	static int count = 0;

	@Test void increment() {
		count++;
		assertEquals(1, count);
	}

	@Test void incrementTwice() {
		count += 2;
		assertEquals(2, count);
	}

	public static void main(String[] args) {
		RunTests.run(CounterTest.class);
		// increment passes; incrementTwice fails: expected: <2> but was: <3> (in the JUnit 5.10.2 order)
	}
}

/* Expected output:
[PASSED] CounterTest > increment()
[FAILED] CounterTest > incrementTwice()
---- Summary ----
Tests found : 2
Passed      : 1
Failed      : 1
  FAILED: incrementTwice() -> expected: <2> but was: <3>
*/
