import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// Both tests pass but the sign(0) branch is never tested: coverage is not 100%.
class SignTest {
	@Test
	void positive() {
		assertEquals("positive", Sign.sign(5));
	}

	@Test
	void negative() {
		assertEquals("negative", Sign.sign(-3));
	}

	public static void main(String[] args) {
		RunTests.run(SignTest.class);   // 2 tests, 2 passed
	}
}

/* Expected output:
[PASSED] SignTest > positive()
[PASSED] SignTest > negative()
---- Summary ----
Tests found : 2
Passed      : 2
Failed      : 0
*/
