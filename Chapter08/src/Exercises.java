import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

// Exercises 1-3: line/word/character counter, a file of squares, serializing an int array.
public class Exercises {

	// (1) text.txt: "Reading a file / and writing it / (blank line) / very easy"
	static void exercise1() throws IOException {
		Files.writeString(Path.of("text.txt"), "Reading a file\nand writing it\n\nvery easy\n");

		int lineCount = 0, wordCount = 0, charCount = 0;
		try (BufferedReader br = new BufferedReader(new FileReader("text.txt"))) {
			String line;
			while ((line = br.readLine()) != null) {
				lineCount++;
				charCount += line.length();
				String trimmed = line.trim();
				if (!trimmed.isEmpty()) wordCount += trimmed.split("\\s+").length;
			}
		} catch (IOException e) {
			System.err.println("Error: " + e.getMessage());
		}
		System.out.println(lineCount + " lines, " + wordCount + " words, "
				+ charCount + " characters");   // 4 lines, 8 words, 37 characters

		Files.delete(Path.of("text.txt"));
	}

	// (2) for n = 5 the lines "i i*i" are written, then the squares are summed
	static void exercise2() throws IOException {
		Scanner keyboard = new Scanner("5\n");   // in the slides: new Scanner(System.in)
		try (PrintWriter pw = new PrintWriter(new FileWriter("squares.txt"))) {
			int n = keyboard.nextInt();
			for (int i = 1; i <= n; i++) {
				pw.println(i + " " + i * i);
			}
		}
		int total = 0;
		try (Scanner file = new Scanner(new File("squares.txt"))) {
			while (file.hasNextInt()) {
				file.nextInt();                // i
				total += file.nextInt();       // i * i
			}
		}
		System.out.println("Sum of squares: " + total);   // Sum of squares: 55

		Files.delete(Path.of("squares.txt"));
	}

	// (3) an int array is an object too: it can be serialized directly
	static void exercise3() throws IOException, ClassNotFoundException {
		int[] numbers = {3, 1, 4, 1, 5};
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("numbers.ser"))) {
			out.writeObject(numbers);
		}
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("numbers.ser"))) {
			int[] loaded = (int[]) in.readObject();
			int total = 0;
			for (int x : loaded) total += x;
			System.out.println(loaded.length + " elements, total " + total);   // 5 elements, total 14
		}

		Files.delete(Path.of("numbers.ser"));
	}

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		exercise1();
		exercise2();
		exercise3();
	}
}

/* Expected output:
4 lines, 8 words, 37 characters
Sum of squares: 55
5 elements, total 14
*/
