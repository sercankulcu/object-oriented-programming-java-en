import java.util.stream.IntStream;

// The same problem with two paradigms: imperative (changing state step by step)
// and functional (saying what is wanted with IntStream).
public class Paradigm {
	public static void main(String[] args) {
		// Imperative: change state step by step
		int sum = 0;
		for (int i = 1; i <= 5; i++) {
			sum = sum + i;
		}
		System.out.println("Imperative: " + sum);  // Imperative: 15

		// Functional (Java 8+): say what you want
		int result = IntStream.rangeClosed(1, 5).sum();
		System.out.println("Functional: " + result);  // Functional: 15
	}
}

/* Expected output:
Imperative: 15
Functional: 15
*/
