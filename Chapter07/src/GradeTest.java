import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Parameterized tests: the same test method runs once for each CSV row,
// so the boundary values are tested with a single method (needs junit-jupiter-params).
class GradeTest {

	@ParameterizedTest
	@CsvSource({"0, FF", "49, FF", "50, CC", "59, CC",
				"60, CB", "89, BA", "90, AA", "100, AA"})
	void boundaries(int score, String expected) {
		assertEquals(expected, Grade.letterGrade(score));
	}

	@Test
	void outOfRangeRejected() {
		assertThrows(IllegalArgumentException.class,
			() -> Grade.letterGrade(-1));
		assertThrows(IllegalArgumentException.class,
			() -> Grade.letterGrade(101));
	}

	public static void main(String[] args) {
		RunTests.run(GradeTest.class);
		// [PASSED] boundaries(int, String) > [1] 0, FF
		// ... [8] 100, AA and outOfRangeRejected(): 9 tests, 9 passed
	}
}

/* Expected output:
[PASSED] boundaries(int, String) > [1] 0, FF
[PASSED] boundaries(int, String) > [2] 49, FF
[PASSED] boundaries(int, String) > [3] 50, CC
[PASSED] boundaries(int, String) > [4] 59, CC
[PASSED] boundaries(int, String) > [5] 60, CB
[PASSED] boundaries(int, String) > [6] 89, BA
[PASSED] boundaries(int, String) > [7] 90, AA
[PASSED] boundaries(int, String) > [8] 100, AA
[PASSED] GradeTest > outOfRangeRejected()
---- Summary ----
Tests found : 9
Passed      : 9
Failed      : 0
*/
