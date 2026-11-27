import java.util.Locale;

// Palindrome: cleans the text, reverses it and compares.
// The Clean and Reverse sub-steps of the pseudocode are written as methods.
public class Palindrome {

	// Clean: lowercase, no spaces or punctuation
	static String clean(String inputText) {
		return inputText.toLowerCase(Locale.ROOT)
				.replaceAll("[^\\p{L}\\p{N}]", "");
	}

	// Reverse: writes the text from the end to the start
	static String reverse(String cleanText) {
		return new StringBuilder(cleanText).reverse().toString();
	}

	static void run(String inputText) {
		String cleanText = clean(inputText);
		String reversed = reverse(cleanText);
		if (cleanText.equals(reversed)) {
			System.out.println("The text is a palindrome.");
		} else {
			System.out.println("The text is not a palindrome.");
		}
	}

	public static void main(String[] args) {
		run("abcba");  // The text is a palindrome.
		run("Hello");  // The text is not a palindrome.
	}
}

/* Expected output:
The text is a palindrome.
The text is not a palindrome.
*/
