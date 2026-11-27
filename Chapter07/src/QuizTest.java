import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Sample problem 1: which test passes, which one fails? (b and d fail on purpose)
class QuizTest {
	@Test void a() { assertEquals(7, 3 + 4); }
	@Test void b() { assertEquals(0.3, 0.1 + 0.2); }
	@Test void c() { assertTrue("Java".length() == 4); }
	@Test void d() { assertThrows(ArithmeticException.class,
			() -> System.out.println(10 / 2)); }

	public static void main(String[] args) {
		RunTests.run(QuizTest.class);
		// a passes; b fails: expected: <0.3> but was: <0.30000000000000004>; c passes;
		// d fails: Expected java.lang.ArithmeticException to be thrown, but nothing was thrown. (prints 5)
	}
}

/* Expected output:
[PASSED] QuizTest > a()
[FAILED] QuizTest > b()
[PASSED] QuizTest > c()
5
[FAILED] QuizTest > d()
---- Summary ----
Tests found : 4
Passed      : 2
Failed      : 2
  FAILED: b() -> expected: <0.3> but was: <0.30000000000000004>
  FAILED: d() -> Expected java.lang.ArithmeticException to be thrown, but nothing was thrown.
*/
