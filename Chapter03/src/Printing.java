// Printing to the Screen: println, print and printf. Output uses the default locale (US: decimal point).
public class Printing {
	public static void main(String[] args) {
		System.out.println("Hello, World!");                 // Hello, World!
		System.out.print("One ");
		System.out.print("line");
		System.out.println();                                // One line
		int age = 20;
		System.out.println("Age: " + age);                   // Age: 20
		System.out.printf("Pi is about %.2f%n", Math.PI);    // Pi is about 3.14
	}
}

/* Expected output:
Hello, World!
One line
Age: 20
Pi is about 3.14
*/
