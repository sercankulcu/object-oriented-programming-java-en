import java.util.Scanner;

// Sequential execution, if, if-else, else-if chains, nested decisions and short-circuit evaluation.
// Input is read from a fixed string instead of the keyboard.
public class Conditionals {

	// Sequential Execution
	static void sequential() {
		int x = 5;
		int y = 10;
		int result = x + y;
		System.out.println(result);                            // 15
	}

	// The if-else Structure: a concrete boolean instead of the condition
	static void ifElse(boolean condition) {
		if (condition) {
			// runs if the condition is true
			System.out.println("condition is true");
		} else {
			// runs if the condition is false
			System.out.println("condition is false");
		}
	}

	// Plain if and Curly Braces
	static void plainIf() {
		int temp = 35;
		if (temp > 30) {
			System.out.println("It's hot!");                   // It's hot!
		}
		System.out.println("The program continues.");         // The program continues.
	}

	// Without curly braces an if covers only the first statement; the indentation misleads
	static void noBraces() {
		int temp = 35;
		if (temp > 40)
			System.out.println("Very hot!");
			System.out.println("Drink water.");                // Drink water.
	}

	// Example: Age Check
	static void ageCheck() {
		int age = 18;
		if (age >= 18) {
			System.out.println("You can get a license.");     // You can get a license.
		} else {
			System.out.println("You cannot get a license.");
		}
	}

	// Example: Absolute Value (input: -7.5)
	static void absoluteValue(String input) {
		Scanner scanner = new Scanner(input);
		System.out.print("Enter a number: ");
		double num = scanner.nextDouble();
		double absValue;
		if (num < 0) {
			absValue = -num;
		} else {
			absValue = num;
		}
		System.out.println("Absolute value: " + absValue);    // Enter a number: Absolute value: 7.5
		scanner.close();
	}

	// The else-if Chain: Letter Grade
	static void letterGrade() {
		int grade = 75;
		if (grade >= 90) {
			System.out.println("A");
		} else if (grade >= 80) {
			System.out.println("B");
		} else if (grade >= 70) {
			System.out.println("C");                           // C
		} else if (grade >= 60) {
			System.out.println("D");
		} else {
			System.out.println("F");
		}
	}

	// Nested Decisions (Nesting): cond1 and cond2 are concrete booleans
	static void nestedDecision(boolean cond1, boolean cond2) {
		if (cond1) {
			if (cond2) {
				// cond1 AND cond2 true
				System.out.println("cond1 and cond2 are true");
			}
		} else {
			// cond1 false
			System.out.println("cond1 is false");
		}
	}

	// Nested Decision: Letter Grade
	static void nestedLetterGrade() {
		int grade = 85;
		if (grade >= 60) {
			if (grade >= 90) {
				System.out.println("Letter grade: A");
			} else {
				System.out.println("Letter grade: B");         // Letter grade: B
			}
		} else {
			System.out.println("Letter grade: F");
		}
	}

	// Short-Circuit: Code Tracing
	static void shortCircuit() {
		int a = 10, b = 0, count = 0;
		boolean s1 = b != 0 && a / b > 2;      // the right side never runs: no division by zero
		boolean s2 = b == 0 || ++count > 0;    // left is true: ++count does not run
		boolean s3 = b == 0 && ++count > 0;    // left is true: ++count runs
		System.out.println(s1 + " " + s2 + " " + s3);          // false true true
		System.out.println("count = " + count);                // count = 1
	}

	public static void main(String[] args) {
		sequential();
		ifElse(true);                                          // condition is true
		ifElse(false);                                         // condition is false
		plainIf();
		noBraces();
		ageCheck();
		absoluteValue("-7.5");
		letterGrade();
		nestedDecision(true, true);                            // cond1 and cond2 are true
		nestedDecision(false, true);                           // cond1 is false
		nestedLetterGrade();
		shortCircuit();
	}
}

/* Expected output:
15
condition is true
condition is false
It's hot!
The program continues.
Drink water.
You can get a license.
Enter a number: Absolute value: 7.5
C
cond1 and cond2 are true
cond1 is false
Letter grade: B
false true true
count = 1
*/
