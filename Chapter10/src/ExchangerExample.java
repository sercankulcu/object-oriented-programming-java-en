import java.util.concurrent.Exchanger;

// Exchanger: two threads swap their data at a meeting point; the one that arrives first
// waits for the other.
public class ExchangerExample {
	static void swap(Exchanger<String> ex, String data, int ms) {
		try {
			System.out.println("sending: " + data);
			Thread.sleep(ms);
			String got = ex.exchange(data);   // wait for the other
			System.out.println(data + " owner got: " + got);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) throws InterruptedException {
		Output.capture();   // the order of the lines may vary: they are printed sorted at the end
		Exchanger<String> exchanger = new Exchanger<>();
		// The first thread sends "Data 1" after 2 s
		new Thread(() -> swap(exchanger, "Data 1", 2000)).start();
		// The second thread sends "Data 2" after 1 s
		new Thread(() -> swap(exchanger, "Data 2", 1000)).start();
		Output.waitForOthers();   // added: wait until the threads are finished
		Output.printSorted();
		// Data 1 owner got: Data 2
		// Data 2 owner got: Data 1
		// sending: Data 1
		// sending: Data 2
		// (time order: two "sending" lines, then after 2 s the two "owner got" lines)
	}
}

/* Expected output:
Data 1 owner got: Data 2
Data 2 owner got: Data 1
sending: Data 1
sending: Data 2
*/
