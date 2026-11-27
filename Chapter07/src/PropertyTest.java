import java.util.Random;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// The QuickCheck idea with plain JUnit: for 1000 random texts, "reversing twice gives the same text".
class PropertyTest {

	static String randomText(Random r) {
		int len = r.nextInt(20);      // 0..19
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < len; i++) {
			sb.append((char) ('a' + r.nextInt(26)));
		}
		return sb.toString();
	}

	@Test
	void reverseTwiceGivesSame() {
		Random r = new Random(42);    // fixed seed
		for (int k = 0; k < 1000; k++) {
			String s = randomText(r);
			String t = TextUtils.reverse(s);
			assertEquals(s, TextUtils.reverse(t));
		}
	}

	public static void main(String[] args) {
		RunTests.run(PropertyTest.class);   // 1 test (1000 inputs), 1 passed
	}
}

/* Expected output:
[PASSED] PropertyTest > reverseTwiceGivesSame()
---- Summary ----
Tests found : 1
Passed      : 1
Failed      : 0
*/
