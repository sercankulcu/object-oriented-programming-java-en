import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// The AAA pattern: Arrange, Act, Assert.
class AaaTest {

	@Test
	void withdrawReducesBalance() {
		// Arrange
		BankAccount acct = new BankAccount(100);
		// Act
		acct.withdraw(30);
		// Assert
		assertEquals(70.0, acct.getBalance(), 0.001);
	}

	public static void main(String[] args) {
		RunTests.run(AaaTest.class);   // 1 test, 1 passed
	}
}

/* Expected output:
[PASSED] AaaTest > withdrawReducesBalance()
---- Summary ----
Tests found : 1
Passed      : 1
Failed      : 0
*/
