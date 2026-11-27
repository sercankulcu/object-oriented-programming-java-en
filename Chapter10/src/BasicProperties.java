import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

// The basic properties of a thread (name, id, priority, group, daemon, state)
// and the groups of all threads in the JVM.
public class BasicProperties {

	static void properties() {
		Thread t = Thread.currentThread();   // the running thread
		System.out.println("Name    : " + t.getName());           // Name    : main
		// threadId(): Java 19+ (getId() before that)
		System.out.println("ID      : " + t.threadId());          // ID      : 1
		System.out.println("Priority: " + t.getPriority());       // Priority: 5
		String group = t.getThreadGroup().getName();
		System.out.println("Group   : " + group);                 // Group   : main
		System.out.println("Daemon  : " + t.isDaemon());          // Daemon  : false
		System.out.println("State   : " + t.getState());          // State   : RUNNABLE
	}

	// Thread groups: the order of the set can change on every run, so
	// the lines are first put into a list and sorted (the slides print them directly).
	static void groups() {
		Set<Thread> all =
				Thread.getAllStackTraces().keySet();
		List<String> lines = new ArrayList<>();
		for (Thread t : all) {
			lines.add(t.getThreadGroup().getName()
					+ "  " + t.getName()
					+ "  daemon=" + t.isDaemon());
		}
		Collections.sort(lines);
		for (String s : lines)
			System.out.println(s);
		// InnocuousThreadGroup  Common-Cleaner  daemon=true
		// main  main  daemon=false
		// system  Attach Listener  daemon=true
		// system  Finalizer  daemon=true
		// system  Notification Thread  daemon=true
		// system  Reference Handler  daemon=true
		// system  Signal Dispatcher  daemon=true
	}

	public static void main(String[] args) {
		properties();
		groups();
	}
}

/* Note: the output of this program varies on every run: the JVM's own threads (Attach Listener,
   Finalizer, ...) differ by version and environment; the block below is a sample run. */
/* Expected output:
Name    : main
ID      : 1
Priority: 5
Group   : main
Daemon  : false
State   : RUNNABLE
InnocuousThreadGroup  Common-Cleaner  daemon=true
main  main  daemon=false
system  Attach Listener  daemon=true
system  Finalizer  daemon=true
system  Notification Thread  daemon=true
system  Reference Handler  daemon=true
system  Signal Dispatcher  daemon=true
*/
