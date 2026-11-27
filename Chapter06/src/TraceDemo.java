// Reading a stack trace: the top line is where the exception occurred, the lines
// below are the call chain. So that the program ends with 0, main catches the exception and prints the trace.
public class TraceDemo {
	static int len(String text) {
		return text.length();
	}
	static void show(String name) {
		System.out.println(name + ": " + len(name));
	}
	public static void main(String[] args) {
		try {
			show("Ali");     // Ali: 3
			show(null);
			System.out.println("Done");
		} catch (NullPointerException e) {
			// java.lang.NullPointerException: Cannot invoke "String.length()" because "<parameter1>" is null (javac without -g does not keep the variable name)
			//     at TraceDemo.len, at TraceDemo.show, at TraceDemo.main
			e.printStackTrace(System.out);
		}
	}
}

/* Expected output:
Ali: 3
java.lang.NullPointerException: Cannot invoke "String.length()" because "<parameter1>" is null
	at TraceDemo.len(TraceDemo.java:5)
	at TraceDemo.show(TraceDemo.java:8)
	at TraceDemo.main(TraceDemo.java:13)
*/
