import java.util.ArrayList;
import java.util.List;

import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.TestPlan;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;
import org.junit.platform.launcher.listeners.TestExecutionSummary;

import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClass;

// Runs all the JUnit 5 test classes of the chapter with the JUnit Platform Launcher API,
// prints the result of every test and a summary at the end. Some tests fail on purpose;
// the program still exits with 0.
public class RunTests {

	// All the test classes on the slides (in slide order)
	static final Class<?>[] TEST_CLASSES = {
		CalculatorTest.class, AaaTest.class, BankAccountTest.class,
		BankExceptionTest.class, LifecycleTest.class, ArrayUtilsTest.class,
		GradeTest.class, TestNamesTest.class, DieTest.class, SignTest.class,
		PropertyTest.class, PropertyTest2.class, QuizTest.class, CounterTest.class
	};

	// Runs the given test classes, prints the results and the summary
	public static TestExecutionSummary run(Class<?>... classes) {
		List<DiscoverySelector> selectors = new ArrayList<>();
		for (Class<?> cls : classes) {
			selectors.add(selectClass(cls));
		}
		LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
				.selectors(selectors).build();
		Launcher launcher = LauncherFactory.create();
		SummaryGeneratingListener summary = new SummaryGeneratingListener();
		launcher.execute(request, summary, new ResultPrinter());

		TestExecutionSummary s = summary.getSummary();
		System.out.println("---- Summary ----");
		System.out.println("Tests found : " + s.getTestsFoundCount());
		System.out.println("Passed      : " + s.getTestsSucceededCount());
		System.out.println("Failed      : " + s.getTestsFailedCount());
		for (TestExecutionSummary.Failure f : s.getFailures()) {
			System.out.println("  FAILED: " + f.getTestIdentifier().getDisplayName()
					+ " -> " + f.getException().getMessage());
		}
		return s;
	}

	// Prints a "[PASSED]" or "[FAILED]" line when each test finishes
	static class ResultPrinter implements TestExecutionListener {
		private TestPlan plan;

		@Override
		public void testPlanExecutionStarted(TestPlan plan) {
			this.plan = plan;
		}

		@Override
		public void executionFinished(TestIdentifier id, TestExecutionResult result) {
			if (!id.isTest()) {
				return;
			}
			String parent = plan.getParent(id).map(TestIdentifier::getDisplayName).orElse("");
			boolean passed = result.getStatus() == TestExecutionResult.Status.SUCCESSFUL;
			System.out.println((passed ? "[PASSED] " : "[FAILED] ") + parent + " > " + id.getDisplayName());
		}
	}

	public static void main(String[] args) {
		run(TEST_CLASSES);
		// Tests that fail on purpose: BankExceptionTest.wrongExpectation, ArrayUtilsTest.allNegativeArray,
		// PropertyTest2, QuizTest.b, QuizTest.d and CounterTest.incrementTwice.
		// Summary: Tests found : 35, Passed : 29, Failed : 6
	}
}

/* Expected output:
[PASSED] CalculatorTest > addsTwoNumbers()
[PASSED] CalculatorTest > multipliesByNegative()
[PASSED] AaaTest > withdrawReducesBalance()
[PASSED] BankAccountTest > overdraftThrows()
[PASSED] BankAccountTest > depositIncreasesBalance()
[PASSED] BankExceptionTest > negativeDepositRejected()
[FAILED] BankExceptionTest > wrongExpectation()
[PASSED] BankExceptionTest > overdraftMessage()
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
[PASSED] ArrayUtilsTest > positiveArray()
[FAILED] ArrayUtilsTest > allNegativeArray()
[PASSED] boundaries(int, String) > [1] 0, FF
[PASSED] boundaries(int, String) > [2] 49, FF
[PASSED] boundaries(int, String) > [3] 50, CC
[PASSED] boundaries(int, String) > [4] 59, CC
[PASSED] boundaries(int, String) > [5] 60, CB
[PASSED] boundaries(int, String) > [6] 89, BA
[PASSED] boundaries(int, String) > [7] 90, AA
[PASSED] boundaries(int, String) > [8] 100, AA
[PASSED] GradeTest > outOfRangeRejected()
[PASSED] TestNamesTest > test1()
[PASSED] TestNamesTest > noDiscountForFive()
[PASSED] TestNamesTest > discountForSixItems()
[PASSED] DieTest > sameSeedSameRolls()
[PASSED] SignTest > positive()
[PASSED] SignTest > negative()
[PASSED] PropertyTest > reverseTwiceGivesSame()
[FAILED] PropertyTest2 > maxIsLargestElement()
[PASSED] QuizTest > a()
[FAILED] QuizTest > b()
[PASSED] QuizTest > c()
5
[FAILED] QuizTest > d()
[PASSED] CounterTest > increment()
[FAILED] CounterTest > incrementTwice()
---- Summary ----
Tests found : 35
Passed      : 29
Failed      : 6
  FAILED: wrongExpectation() -> Expected java.lang.IllegalStateException to be thrown, but nothing was thrown.
  FAILED: allNegativeArray() -> expected: <-2> but was: <0>
  FAILED: maxIsLargestElement() -> Counterexample: [-60, -69, -39, -65, -13] ==> expected: <true> but was: <false>
  FAILED: b() -> expected: <0.3> but was: <0.30000000000000004>
  FAILED: d() -> Expected java.lang.ArithmeticException to be thrown, but nothing was thrown.
  FAILED: incrementTwice() -> expected: <2> but was: <3>
*/
