import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

// A property test finds the bug in the first version of ArrayUtils.max (it fails on purpose):
// for an array whose elements are all negative, the result is not in the array.
class PropertyTest2 {

	@Test
	void maxIsLargestElement() {
		Random r = new Random(7);
		for (int k = 0; k < 1000; k++) {
			int[] arr = new int[1 + r.nextInt(5)];
			for (int i = 0; i < arr.length; i++) {
				arr[i] = r.nextInt(201) - 100;      // -100..100
			}
			int best = ArrayUtils.max(arr);
			boolean found = false;
			for (int x : arr) {
				assertTrue(best >= x);              // property 1
				if (x == best) found = true;
			}
			assertTrue(found,                       // property 2
				"Counterexample: " + Arrays.toString(arr));
		}
	}

	public static void main(String[] args) {
		RunTests.run(PropertyTest2.class);
		// FAILED: maxIsLargestElement() -> Counterexample: [-60, -69, -39, -65, -13] ==> expected: <true> but was: <false>
	}
}

/* Expected output:
[FAILED] PropertyTest2 > maxIsLargestElement()
---- Summary ----
Tests found : 1
Passed      : 0
Failed      : 1
  FAILED: maxIsLargestElement() -> Counterexample: [-60, -69, -39, -65, -13] ==> expected: <true> but was: <false>
*/
