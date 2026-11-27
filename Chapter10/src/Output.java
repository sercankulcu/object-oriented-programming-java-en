import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Helper class: captures the lines written by threads and prints them sorted.
// The order of the lines depends on thread scheduling, so the examples use this;
// that way the program gives the same output on every run.
public class Output {
	private static PrintStream original;
	private static ByteArrayOutputStream buffer;

	// Redirects System.out to a buffer
	public static synchronized void capture() {
		original = System.out;
		buffer = new ByteArrayOutputStream();
		System.setOut(new PrintStream(buffer, true));
	}

	// Restores System.out, sorts the captured lines and prints them
	public static synchronized void printSorted() {
		printSorted(null, null);
	}

	// Same, but first replaces pattern -> replacement in every line (for names and numbers that vary)
	public static synchronized void printSorted(String pattern, String replacement) {
		System.out.flush();
		System.setOut(original);
		List<String> lines = new ArrayList<>();
		for (String s : buffer.toString().split("\\R")) {
			if (s.isEmpty())
				continue;
			lines.add(pattern == null ? s : s.replaceAll(pattern, replacement));
		}
		Collections.sort(lines);
		for (String s : lines)
			System.out.println(s);
	}

	// Waits for all non-daemon threads of the main group other than the main thread
	public static void waitForOthers() throws InterruptedException {
		for (Thread t : Thread.getAllStackTraces().keySet()) {
			ThreadGroup g = t.getThreadGroup();
			if (t != Thread.currentThread() && !t.isDaemon()
					&& g != null && g.getName().equals("main"))
				t.join();
		}
	}

	public static void main(String[] args) throws InterruptedException {
		capture();
		Thread a = new Thread(() -> System.out.println("b: second"));
		Thread b = new Thread(() -> System.out.println("a: first"));
		a.start();
		b.start();
		waitForOthers();
		printSorted();
		// a: first
		// b: second
	}
}

/* Expected output:
a: first
b: second
*/
