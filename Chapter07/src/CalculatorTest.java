import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// The first JUnit test: assertEquals checks the result, there is no need to look at the screen.
// Gradle dependency (on the slide): testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
class CalculatorTest {

	@Test
	void addsTwoNumbers() {
		Calculator calc = new Calculator();
		assertEquals(5, calc.add(2, 3));
	}

	@Test
	void multipliesByNegative() {
		Calculator calc = new Calculator();
		assertEquals(-6, calc.multiply(2, -3));
	}

	public static void main(String[] args) {
		RunTests.run(CalculatorTest.class);   // 2 tests, 2 passed
	}
}

/* Expected output:
[PASSED] CalculatorTest > addsTwoNumbers()
[PASSED] CalculatorTest > multipliesByNegative()
---- Summary ----
Tests found : 2
Passed      : 2
Failed      : 0
*/
