import java.io.FileNotFoundException;
import java.io.FileReader;

// A checked exception (FileNotFoundException) is either declared (throws) or
// handled (try-catch). An unchecked exception (ArithmeticException) is prevented.
public class CheckedException {

	// Checked Exception
	// public void readFile() {
	//   FileReader reader = new FileReader("data.txt");
	// }
	// compile error: unreported exception FileNotFoundException;
	//   must be caught or declared to be thrown
	// Fix: declare it with throws
	public void readFile() throws FileNotFoundException {
		// The file-reading code
		FileReader reader = new FileReader("data.txt");
	}

	// Solving by Handling
	public static void readFile2() {
		try {
			FileReader reader = new FileReader("data.txt");
			// The file-reading code
		} catch (FileNotFoundException e) {
			// The checked exception is handled here
			System.err.println("File not found: " + e.getMessage());
			// Rethrow if needed:
			// throw e;
		}
	}

	// Unchecked Exception: the first version (no prevention)
	static class Unguarded {
		public void divide(int num, int den) {
			// Unchecked exception: ArithmeticException
			int result = num / den;
		}
	}

	// Unchecked Exception: the version with prevention
	static class Guarded {
		public void divide(int num, int den) {
			if (den == 0) {   // prevention
				System.out.println("Divisor cannot be 0");
				return;
			}
			int result = num / den;
		}
	}

	// Calling a Method That Throws an Exception
	static class Caller {
		public void readFile() throws FileNotFoundException {
			// The file-reading code
		}

		void call() {
			try {
				readFile();
			} catch (FileNotFoundException e) {
				// Code to cope with the missing file
				System.err.println("File not found: " + e.getMessage());
			}
		}

		// Passing it up instead of handling it
		public void makeReport() throws FileNotFoundException {
			readFile();
		}
	}

	public static void main(String[] args) {
		try {
			new CheckedException().readFile();
		} catch (FileNotFoundException e) {
			System.out.println("main caught: " + e.getMessage());  // main caught: data.txt (The system cannot find the file specified)
		}
		readFile2();   // (stderr) File not found: data.txt (The system cannot find the file specified)

		try {
			new Unguarded().divide(10, 0);
		} catch (ArithmeticException e) {
			System.out.println("Unguarded: " + e);   // Unguarded: java.lang.ArithmeticException: / by zero
		}
		new Guarded().divide(10, 0);                 // Divisor cannot be 0

		Caller c = new Caller();
		c.call();   // readFile throws no error: no output
		try {
			c.makeReport();
			System.out.println("report ready");       // report ready
		} catch (FileNotFoundException e) {
			System.out.println(e);
		}
	}
}

/* Expected output:
main caught: data.txt (The system cannot find the file specified)
File not found: data.txt (The system cannot find the file specified)
Unguarded: java.lang.ArithmeticException: / by zero
Divisor cannot be 0
report ready
*/
