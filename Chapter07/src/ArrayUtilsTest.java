import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// A failing test: allNegativeArray catches the bug in ArrayUtils.max (it fails on purpose).
class ArrayUtilsTest {

	@Test
	void positiveArray() {
		int[] arr = {3, 9, 4};
		assertEquals(9, ArrayUtils.max(arr));
	}

	@Test
	void allNegativeArray() {
		int[] arr = {-5, -2, -8};
		assertEquals(-2, ArrayUtils.max(arr));
	}

	public static void main(String[] args) {
		RunTests.run(ArrayUtilsTest.class);
		// FAILED: allNegativeArray() -> expected: <-2> but was: <0>
	}
}

/* Expected output:
[PASSED] ArrayUtilsTest > positiveArray()
[FAILED] ArrayUtilsTest > allNegativeArray()
---- Summary ----
Tests found : 2
Passed      : 1
Failed      : 1
  FAILED: allNegativeArray() -> expected: <-2> but was: <0>
*/
