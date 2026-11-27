import java.util.Scanner;

// First example: reading from the input stream (System.in), writing to the output (System.out) and error (System.err) streams.
// A fixed input is used instead of the keyboard: as if the user had typed "42".
public class StreamDemo {
	public static void main(String[] args) {
		// Read data from the input stream
		Scanner scanner = new Scanner("42\n");   // in the slides: new Scanner(System.in)
		int userInput = scanner.nextInt();
		// Write data to the output stream
		System.out.println("Hello, World!");                      // Hello, World!
		System.out.println("You entered: " + userInput);          // You entered: 42
		System.err.println("This line went to stderr.");          // This line went to stderr.
	}
}

/* Expected output:
Hello, World!
You entered: 42
This line went to stderr.
*/
