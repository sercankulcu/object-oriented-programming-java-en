import java.util.Random;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// Two dice built with the same seed give the same result in 100 rolls: the test gives the same result on every run.
class DieTest {

	@Test
	void sameSeedSameRolls() {
		Die d1 = new Die(new Random(42));
		Die d2 = new Die(new Random(42));
		for (int i = 0; i < 100; i++) {
			assertEquals(d1.roll(), d2.roll());
		}
	}

	public static void main(String[] args) {
		RunTests.run(DieTest.class);   // 1 test, 1 passed
	}
}

/* Expected output:
[PASSED] DieTest > sameSeedSameRolls()
---- Summary ----
Tests found : 1
Passed      : 1
Failed      : 0
*/
