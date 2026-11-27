import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// The test lifecycle: @BeforeAll/@AfterAll run once, @BeforeEach/@AfterEach run for every test.
class LifecycleTest {

	@BeforeAll
	static void start() { System.out.println("BeforeAll"); }

	@BeforeEach
	void setUp() { System.out.println("  BeforeEach"); }

	@Test
	void testA() { System.out.println("    testA"); }

	@Test
	void testB() { System.out.println("    testB"); }

	@AfterEach
	void cleanUp() { System.out.println("  AfterEach"); }

	@AfterAll
	static void finish() { System.out.println("AfterAll"); }

	public static void main(String[] args) {
		RunTests.run(LifecycleTest.class);
		// BeforeAll
		//   BeforeEach
		//     testA
		//   AfterEach
		//   BeforeEach
		//     testB
		//   AfterEach
		// AfterAll
	}
}

/* Expected output:
BeforeAll
  BeforeEach
    testA
  AfterEach
[PASSED] LifecycleTest > testA()
  BeforeEach
    testB
  AfterEach
[PASSED] LifecycleTest > testB()
AfterAll
---- Summary ----
Tests found : 2
Passed      : 2
Failed      : 0
*/
