// Uncaught exception: 10 / 0 throws ArithmeticException, the following lines do not
// run. So that the program ends with 0, the body is in run(); main catches it
// and writes the report the JVM would write (exception + stack trace) itself.
public class Crash {
	static void run() {
		int num = 10, den = 0;
		System.out.println("Start");
		int result = num / den;
		System.out.println("Result: " + result);
		System.out.println("Done");
	}

	public static void main(String[] args) {
		try {
			run();   // Start
		} catch (ArithmeticException e) {
			System.out.print("Exception in thread main ");
			e.printStackTrace(System.out);   // java.lang.ArithmeticException: / by zero  at Crash.run(...)
		}
	}
}

/* Expected output:
Start
Exception in thread main java.lang.ArithmeticException: / by zero
	at Crash.run(Crash.java:8)
	at Crash.main(Crash.java:15)
*/
