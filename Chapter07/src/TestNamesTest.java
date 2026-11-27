import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Test names that describe behavior: test1 says nothing, discountForSixItems says something.
// The slide only has the test names; a small Cart class was added for the bodies.
class TestNamesTest {

	// Helper: a discount applies for 6 or more items
	static class Cart {
		private int itemCount;
		void add(int count) { itemCount += count; }
		boolean hasDiscount() { return itemCount >= 6; }
	}

	@Test void test1() {                       // bad name: it is not clear what it tests
		Cart c = new Cart();
		c.add(6);
		assertTrue(c.hasDiscount());
	}
	@Test void discountForSixItems() {         // good name: it describes the behavior
		Cart c = new Cart();
		c.add(6);
		assertTrue(c.hasDiscount());
	}
	@Test void noDiscountForFive() {
		Cart c = new Cart();
		c.add(5);
		assertFalse(c.hasDiscount());
	}

	public static void main(String[] args) {
		RunTests.run(TestNamesTest.class);   // 3 tests, 3 passed
	}
}

/* Expected output:
[PASSED] TestNamesTest > test1()
[PASSED] TestNamesTest > noDiscountForFive()
[PASSED] TestNamesTest > discountForSixItems()
---- Summary ----
Tests found : 3
Passed      : 3
Failed      : 0
*/
