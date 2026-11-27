// Variables: declaration, assignment, char and boolean, naming rules,
// assignment expressions and compound assignment.
public class Variables {

	// Naming Rules: a class name starts with an uppercase letter
	static class StudentRecord { }    // class

	// Basic Programming Elements
	static void basicElements() {
		int number = 5;
		if (number > 0) {
			System.out.println("The number is positive.");  // The number is positive.
		} else {
			System.out.println("The number is negative or zero.");
		}
	}

	// Variables: declaration
	static void declaration() {
		int id, checkCount, currentCount;
		double amount, interestRate;
		char answer;
		id = 1; checkCount = 2; currentCount = 3;
		amount = 100.0; interestRate = 0.05;
		answer = 'Y';
		System.out.println(id + " " + checkCount + " " + currentCount + " "
				+ amount + " " + interestRate + " " + answer);  // 1 2 3 100.0 0.05 Y
	}

	// Declaration and Assignment Tracing
	static void declarationAndAssignment() {
		int age;
		age = 25;
		double height = 1.78;
		age = age + 1;
		char letter = 'K';
		System.out.println(age + " " + height + " " + letter);  // 26 1.78 K
	}

	// char and boolean
	static void charAndBoolean() {
		char letter = 'A';
		boolean isTrue = true;
		System.out.println(letter);    // A
		System.out.println(isTrue);    // true
		System.out.println(!isTrue);   // false
	}

	// Naming Rules
	static void naming() {
		StudentRecord record = new StudentRecord();
		String fullName;           // variable
		boolean isMarried;         // yes/no
		final int MAX_COUNT = 100; // constant
		fullName = "Ali Veli";
		isMarried = false;
		System.out.println(fullName + " " + isMarried + " " + MAX_COUNT
				+ " " + (record != null));  // Ali Veli false 100 true
	}

	// Assignment Expressions
	static void assignmentExpressions() {
		int number, result;
		int number1 = 4, number2 = 6;
		String name;

		number = 10;                // literal value
		result = number1 + number2; // sum: 10
		name = "Ahmet";             // text
		number = number * 2;        // 10 -> 20
		System.out.println(number + " " + result + " " + name);  // 20 10 Ahmet
	}

	// Compound Assignment Tracing
	static void compoundAssignment() {
		int x = 5;
		int y = 10;
		x = x + y;
		x -= y;
		x *= 2;
		x /= 4;
		x %= 3;
		System.out.println("x = " + x + ", y = " + y);  // x = 2, y = 10
	}

	public static void main(String[] args) {
		basicElements();
		declaration();
		declarationAndAssignment();
		charAndBoolean();
		naming();
		assignmentExpressions();
		compoundAssignment();
	}
}

/* Expected output:
The number is positive.
1 2 3 100.0 0.05 Y
26 1.78 K
A
true
false
Ali Veli false 100 true
20 10 Ahmet
x = 2, y = 10
*/
