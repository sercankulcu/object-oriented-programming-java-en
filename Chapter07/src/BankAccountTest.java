import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// @BeforeEach: a new account is prepared before every test; the tests do not affect each other.
class BankAccountTest {
	private BankAccount acct;

	@BeforeEach
	void setUp() {
		acct = new BankAccount(100);
	}

	@Test
	void depositIncreasesBalance() {
		acct.deposit(50);
		assertEquals(150.0, acct.getBalance(), 0.001);
	}

	@Test
	void overdraftThrows() {
		assertThrows(IllegalStateException.class,
			() -> acct.withdraw(500));
		assertEquals(100.0, acct.getBalance(), 0.001);
	}

	public static void main(String[] args) {
		RunTests.run(BankAccountTest.class);   // 2 tests, 2 passed
	}
}

/* Expected output:
[PASSED] BankAccountTest > overdraftThrows()
[PASSED] BankAccountTest > depositIncreasesBalance()
---- Summary ----
Tests found : 2
Passed      : 2
Failed      : 0
*/
