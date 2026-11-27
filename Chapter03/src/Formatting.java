import java.util.Locale;

// printf and String.format: width, precision, left alignment, conversion characters.
// The outputs in the notes use the Turkish locale (decimal comma, thousands separator dot),
// so the default locale is set to tr-TR explicitly.
public class Formatting {

	// printf: Example / Width and Precision: Visual
	static void printfExample() {
		int i = 3;
		float f = -17;
		String s = "java";

		System.out.printf("x: %d y: %f s: %s\n", i, f, s);           // x: 3 y: -17,000000 s: java
		System.out.printf("x: %4d y: %5.2f s: %6s\n", i, f, s);      // x:    3 y: -17,00 s:   java
		System.out.printf("x: %-4d y: %-7.2f s: %-6s\n", i, f, s);   // x: 3    y: -17,00  s: java__
		System.out.printf("x: %-4d y: %-6.3f s: %-6s\n", i, f, s);   // x: 3    y: -17,000 s: java__
		// (__ two spaces)
	}

	// String.format
	static void stringFormat() {
		System.out.printf("|%5s|%-5s|%05d|%.1f|%n", "ab", "ab", 42, 3.14159);   // |   ab|ab   |00042|3,1|
		System.out.printf("%c %b %e %x %%%n", 'Z', true, 1234.5, 255);          // Z true 1,234500e+03 ff %
		String msg = String.format("%s: %d points", "Ayşe", 85);
		System.out.println(msg);                                                // Ayşe: 85 points
		System.out.printf("%,d%n", 1234567);                                    // 1.234.567
		System.out.printf(Locale.US, "%.2f%n", 2.5);       // import java.util.Locale;   2.50
		System.out.println("%s = %d".formatted("x", 7));   // Java 15+                   x = 7
	}

	public static void main(String[] args) {
		Locale.setDefault(Locale.forLanguageTag("tr-TR"));
		printfExample();
		stringFormat();
	}
}

/* Expected output:
x: 3 y: -17,000000 s: java
x:    3 y: -17,00 s:   java
x: 3    y: -17,00  s: java  
x: 3    y: -17,000 s: java  
|   ab|ab   |00042|3,1|
Z true 1,234500e+03 ff %
Ayşe: 85 points
1.234.567
2.50
x = 7
*/
