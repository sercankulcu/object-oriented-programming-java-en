// Thread.stop() is no longer supported: since Java 20 it throws UnsupportedOperationException.
// The compiler gives a "removal" warning; this is a deliberate example.
public class StopExample {
	public static void main(String[] args) {
		Thread t = new Thread(() -> { });
		try {
			t.stop();
		} catch (UnsupportedOperationException e) {
			System.out.println("stop(): not supported");   // stop(): not supported
		}
	}
}

/* Expected output:
stop(): not supported
*/
