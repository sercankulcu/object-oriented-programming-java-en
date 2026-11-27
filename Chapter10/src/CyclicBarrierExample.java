import java.util.concurrent.CyclicBarrier;

// CyclicBarrier: three threads meet at the barrier; when the last one arrives the action runs
// and they all continue.
public class CyclicBarrierExample {
	public static void main(String[] args) throws InterruptedException {
		Output.capture();   // the order of the lines may vary: they are printed sorted at the end
		int parties = 3;
		Runnable action = () -> {
			System.out.println("Party complete!");
		};
		CyclicBarrier barrier =
				new CyclicBarrier(parties, action);
		for (int i = 0; i < parties; i++) {
			int no = i + 1;
			new Thread(() -> {
				try {
					System.out.println(no + " waiting");
					// wait for the others
					barrier.await();
					System.out.println(no + " continuing");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}).start();
		}
		Output.waitForOthers();   // added: wait until the threads are finished
		Output.printSorted();
		// 1 continuing
		// 1 waiting
		// 2 continuing
		// 2 waiting
		// 3 continuing
		// 3 waiting
		// Party complete!
		// Real time order: first three "waiting", then "Party complete!", then three "continuing"
		// (in the slides: 1, 2, 3 waiting; Party complete!; 3, 1, 2 continuing).
	}
}

/* Expected output:
1 continuing
1 waiting
2 continuing
2 waiting
3 continuing
3 waiting
Party complete!
*/
