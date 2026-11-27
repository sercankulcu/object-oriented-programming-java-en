import java.util.Scanner;

// Reading strings with Scanner: next reads up to a space, nextLine reads to the end of the line.
// nextInt leaves the line break behind; a nextLine that follows returns an empty string.
// The inputs are read from fixed strings instead of the keyboard.
public class StringInput {

	// Reading Strings with Scanner / next and nextLine: Step by Step
	static void nextAndNextLine(String inputLine) {
		Scanner keyboard = new Scanner(inputLine);
		System.out.println("enter some text");
		String input = keyboard.next();
		System.out.println(input);    // algorithms
		input = keyboard.next();
		System.out.println(input);    // in
		input = keyboard.nextLine();
		System.out.println(input);    //  programming lessons
		keyboard.close();
	}

	// The nextInt and nextLine Trap
	static void trap(String inputs) {
		Scanner keyboard = new Scanner(inputs);
		System.out.print("Age: ");
		int age = keyboard.nextInt();
		System.out.print("Name: ");
		String name = keyboard.nextLine();
		System.out.println("[" + name + "] " + age);             // Age: Name: [] 19
		keyboard.close();
	}

	// The fix for the trap: discard the line break after nextInt
	static void trapFix(String inputs) {
		Scanner keyboard = new Scanner(inputs);
		System.out.print("Age: ");
		int age = keyboard.nextInt();
		keyboard.nextLine();          // discard the line break
		System.out.print("Name: ");
		String name = keyboard.nextLine();
		System.out.println("[" + name + "] " + age);             // Age: Name: [Ayşe] 19
		keyboard.close();
	}

	public static void main(String[] args) {
		nextAndNextLine("algorithms in programming lessons");
		// enter some text
		// algorithms
		// in
		//  programming lessons
		trap("19\nAyşe\n");
		trapFix("19\nAyşe\n");
	}
}

/* Expected output:
enter some text
algorithms
in
 programming lessons
Age: Name: [] 19
Age: Name: [Ayşe] 19
*/
