// try-catch-finally structures: a single catch, multiple catch blocks, which catch
// runs, multi-catch with |, and finally and nested try skeletons.
public class TryCatchExamples {

	// The try and catch Statements
	static void tryAndCatch() {
		try {
			// Code that may fail
			int result = 10 / 0; // Error: ArithmeticException
		} catch (ArithmeticException e) {
			// Handle the error
			System.out.println("error occurred: " + e.getMessage());   // error occurred: / by zero
		}
	}

	// Multiple catch Blocks (skeleton)
	static void multipleCatch() {
		try {
			// Code that may fail
		} catch (ArithmeticException e) {
			// Handle ArithmeticException
		} catch (NullPointerException e) {
			// Handle NullPointerException
		} catch (Exception e) {
			// General case for other kinds of errors
		}
	}

	// Which catch Runs?
	static void divide(String[] input) {
		try {
			int x = Integer.parseInt(input[0]);
			int y = Integer.parseInt(input[1]);
			System.out.println("Result: " + (x / y));
		} catch (NumberFormatException e) {
			System.out.println("Not a number: " + e.getMessage());
		} catch (ArithmeticException e) {
			System.out.println("Zero: " + e.getMessage());
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Missing: " + e.getMessage());
		} finally {
			System.out.println("finally ran");
		}
	}

	// Multi-catch: |
	static void multiCatch() {
		try {
			Object o = "Hello";
			Integer i = (Integer) o;
		} catch (ClassCastException
				| NullPointerException e) {
			System.out.println("Type or null error: "
				+ e.getClass().getSimpleName());   // Type or null error: ClassCastException
		}
		// } catch (FileNotFoundException
		//     | IOException e) {
		// compile error: Alternatives in a multi-catch statement cannot be related
		// by subclassing (FileNotFoundException is a subclass of IOException).
		// Fix: catch only the superclass -> catch (IOException e)
	}

	// The finally Block (skeleton)
	static void finallyBlock() {
		try {
			// Code that may fail
		} catch (Exception e) {
			// General case for other kinds of errors
		} finally {
			// Code that always runs
		}
	}

	// Nested try Blocks (skeleton)
	static void nestedTry() {
		try {
			// Outer try block
			try {
				// Inner try block
				// Code that may fail
			} catch (Exception e) {
				// Inner catch block
			} finally {
				// Inner finally block
			}
		} catch (Exception e) {
			// Outer catch block
		} finally {
			// Outer finally block
		}
	}

	public static void main(String[] args) {
		tryAndCatch();
		multipleCatch();
		divide(new String[] {"10", "abc"});   // Not a number: For input string: "abc"   finally ran
		divide(new String[] {"10", "0"});     // Zero: / by zero   finally ran
		divide(new String[] {"10"});          // Missing: Index 1 out of bounds for length 1   finally ran
		multiCatch();
		finallyBlock();
		nestedTry();
	}
}

/* Expected output:
error occurred: / by zero
Not a number: For input string: "abc"
finally ran
Zero: / by zero
finally ran
Missing: Index 1 out of bounds for length 1
finally ran
Type or null error: ClassCastException
*/
