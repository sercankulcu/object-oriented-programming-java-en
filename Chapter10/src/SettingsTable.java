import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

// ReadWriteLock: many readers can read at the same time, a writer works alone.
public class SettingsTable {
	private final Map<String, String> table =
			new HashMap<>();
	private final ReadWriteLock lock =
			new ReentrantReadWriteLock();

	public String read(String key) {
		lock.readLock().lock();   // acquire the read lock
		try {
			return table.get(key);   // read the data
		} finally {
			lock.readLock().unlock();
		}
	}
	public void write(String key, String value) {
		lock.writeLock().lock();  // acquire the write lock
		try {
			table.put(key, value);   // write the data
		} finally {
			lock.writeLock().unlock();
		}
	}

	public static void main(String[] args) throws InterruptedException {
		SettingsTable s = new SettingsTable();
		s.write("lang", "en");
		Output.capture();   // the order of the two readers may vary: the lines are printed sorted
		Runnable reader = () -> System.out.println(
				Thread.currentThread().getName()
				+ ": " + s.read("lang"));
		Thread r1 = new Thread(reader, "Reader-1");
		Thread r2 = new Thread(reader, "Reader-2");
		r1.start(); r2.start();
		r1.join(); r2.join();
		Output.printSorted();
		// Reader-1: en
		// Reader-2: en
		// (in the run shown in the slides Reader-2 wrote first)
	}
}

/* Expected output:
Reader-1: en
Reader-2: en
*/
