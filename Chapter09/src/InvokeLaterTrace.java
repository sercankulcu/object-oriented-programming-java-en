import javax.swing.SwingUtilities;

// invokeLater leaves the task in the event queue and returns at once; invokeAndWait waits until it is done.
// The tasks run one after another on the event dispatch thread (EDT).
public class InvokeLaterTrace {
	public static void main(String[] a) throws Exception {
		System.out.println("1 main");
		SwingUtilities.invokeLater(
				() -> System.out.println("3 task A"));
		SwingUtilities.invokeLater(
				() -> System.out.println("4 task B"));
		System.out.println("2 main goes on");
		SwingUtilities.invokeAndWait(() -> System.out.println(
				"5 task C, EDT? " + SwingUtilities.isEventDispatchThread()));
		System.out.println("6 main, EDT? "
				+ SwingUtilities.isEventDispatchThread());
		// 1 main
		// 2 main goes on
		// 3 task A
		// 4 task B
		// 5 task C, EDT? true
		// 6 main, EDT? false
		// Note: "2" and "3" are printed by two different threads; because the EDT takes time to start
		// this is always the order in practice, but the order is not guaranteed.
	}
}

/* Expected output:
1 main
2 main goes on
3 task A
4 task B
5 task C, EDT? true
6 main, EDT? false
*/
