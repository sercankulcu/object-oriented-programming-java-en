public class Lint { // -Xlint warnings: fall-through and division by zero; the line numbers are the same as on the slide
	public static void main(String[] args) {
		int day = 2;
		switch (day) {
			case 1:
				System.out.println("Monday");
			case 2:
				System.out.println("Tuesday");        // Tuesday
			case 3:
				System.out.println("Wednesday");      // Wednesday (no break: fall-through)
				break;
		}
		try { int x = 10 / 0; } catch (ArithmeticException e) { System.out.println("caught: " + e); }
	}
}
// Line 13 on the slide: int x = 10 / 0;  -> ArithmeticException at run time: / by zero
// javac -Xlint:all Lint.java -> [divzero] line 13, [fallthrough] lines 7 and 9 (on purpose)
// Output: caught: java.lang.ArithmeticException: / by zero

/* Expected output:
Tuesday
Wednesday
caught: java.lang.ArithmeticException: / by zero
*/
