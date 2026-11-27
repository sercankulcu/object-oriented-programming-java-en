// Programs that do not compile: syntax and static semantic errors. Each faulty
// line is in a comment with the compiler's message; the corrected version follows.
public class CompileErrors {

	// Basic Structures and Syntax
	static void syntax() {
		int x = 5;
		// compile error: int = x 5;
		// Bad.java:3: error: not a statement ... 4 errors
		System.out.println(x);  // 5
	}

	// Static Semantics: the syntax is correct, the types are incompatible
	static void staticSemantics() {
		// compile error: double result = 2.3 / "abc";
		// error: bad operand types for binary operator '/'
		double result = 2.3 / Double.parseDouble("2.3");
		System.out.println(result);  // 1.0
		// compile error: int x = "five";
		// error: incompatible types: String cannot be converted to int
		int x = Integer.parseInt("5");
		System.out.println(x);  // 5
	}

	// Dynamic and Static Typing
	// Python (dynamic):  x = 5; x = "five"; print(x + 1) -> TypeError at run time
	static void staticTyping() {
		int x = 5;
		// compile error: x = "five";
		// error: incompatible types: String cannot be converted to int
		String y = "five";
		System.out.println(x + " " + y);  // 5 five
	}

	// Expressions, Statements and Programs
	static void expressionsAndStatements() {
		double pi = Math.PI;
		// compile error: double d = 3 + System.out.println(pi);
		// error: 'void' type not allowed here
		System.out.println(pi);  // 3.141592653589793
		double d = 3 + pi;
		// compile error: 3 + 4;      // produces a value but has no effect
		// error: not a statement
		int seven = 3 + 4;
		System.out.println(d + " " + seven);  // 6.141592653589793 7
	}

	// Valid? A name cannot start with a digit
	static void isValid() {
		// compile error: int 2age = 20;
		// Ident.java:3: error: not a statement / error: ';' expected (2 errors)
		int age2 = 20;
		System.out.println(age2);  // 20
	}

	// Keywords: a reserved word cannot be a variable name
	static void keywords() {
		// compile error: int new = 5;
		// Keyword.java:3: error: not a statement ... (4 errors in total)
		int newValue = 5;
		System.out.println(newValue);  // 5
	}

	// Initial Value: a local variable must get a value before it is used
	static void initialValue() {
		int counter;
		// compile error: System.out.println(counter);
		// Init.java:4: error: variable counter might not have been initialized
		counter = 0;
		System.out.println(counter);  // 0
	}

	// Comparison Operators: = is assignment, == is comparison
	static void assignmentVsComparison() {
		int x = 10;
		// compile error: if (x = 5) { ... }
		// error: incompatible types: int cannot be converted to boolean
		if (x == 5) {
			System.out.println("five");
		} else {
			System.out.println("not five");  // not five
		}
	}

	public static void main(String[] args) {
		syntax();
		staticSemantics();
		staticTyping();
		expressionsAndStatements();
		isValid();
		keywords();
		initialValue();
		assignmentVsComparison();
	}
}

/* Expected output:
5
1.0
5
5 five
3.141592653589793
6.141592653589793 7
20
5
0
not five
*/
