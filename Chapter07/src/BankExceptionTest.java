import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Testing exceptions: assertThrows returns the exception, so its message can be checked too.
// wrongExpectation fails on purpose: withdraw(50) does not throw.
class BankExceptionTest {

	@Test
	void overdraftMessage() {
		BankAccount acct = new BankAccount(100);
		IllegalStateException e = assertThrows(
			IllegalStateException.class, () -> acct.withdraw(500));
		assertEquals("Insufficient funds", e.getMessage());
	}

	@Test
	void negativeDepositRejected() {
		BankAccount acct = new BankAccount(100);
		assertThrows(IllegalArgumentException.class,
			() -> acct.deposit(-10));
	}

	@Test
	void wrongExpectation() {
		BankAccount acct = new BankAccount(100);
		assertThrows(IllegalStateException.class,
			() -> acct.withdraw(50));
	}

	public static void main(String[] args) {
		RunTests.run(BankExceptionTest.class);
		// FAILED: wrongExpectation() -> Expected java.lang.IllegalStateException to be thrown, but nothing was thrown.
	}
}

/* Expected output:
[PASSED] BankExceptionTest > negativeDepositRejected()
[FAILED] BankExceptionTest > wrongExpectation()
[PASSED] BankExceptionTest > overdraftMessage()
---- Summary ----
Tests found : 3
Passed      : 2
Failed      : 1
  FAILED: wrongExpectation() -> Expected java.lang.IllegalStateException to be thrown, but nothing was thrown.
*/
