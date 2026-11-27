import java.util.Scanner;

// Reading from the keyboard: nextLine reads a line, nextInt reads an integer.
// A fixed input instead of the keyboard: as if "Ayse Yilmaz" and "19" had been typed.
public class ConsoleInput {
	public static void main(String[] args) {
		Scanner keyboard = new Scanner("Ayse Yilmaz\n19\n");   // in the slides: new Scanner(System.in)
		System.out.print("Name: ");
		String name = keyboard.nextLine();
		System.out.print("Age: ");
		int age = keyboard.nextInt();
		int nextYear = age + 1;
		System.out.println("Hello " + name + "!");                    // Name: Age: Hello Ayse Yilmaz!
		System.out.println("Next year you'll be " + nextYear + ".");   // Next year you'll be 20.
		keyboard.close();
		// Since the input is not echoed on the screen, the first line comes out as "Name: Age: Hello Ayse Yilmaz!".
	}
}

/* Expected output:
Name: Age: Hello Ayse Yilmaz!
Next year you'll be 20.
*/
