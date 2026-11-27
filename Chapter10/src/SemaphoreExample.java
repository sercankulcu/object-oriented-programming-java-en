import java.util.concurrent.Semaphore;

// Semaphore: 3 permits; at most 3 threads are inside at the same time, the others wait for a permit.
public class SemaphoreExample {
	public static void main(String[] args) throws InterruptedException {
		Output.capture();   // the order of the lines may vary: they are printed sorted at the end
		int permits = 3;
		Semaphore semaphore = new Semaphore(permits);
		for (int i = 0; i < 5; i++) {
			int no = i + 1;
			new Thread(() -> {
				try {
					semaphore.acquire();   // take a permit
					System.out.println(no + " in");
					Thread.sleep(2000);
					System.out.println(no + " out");
					semaphore.release();   // give the permit back
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}).start();
		}
		Output.waitForOthers();   // added: wait until the threads are finished
		Output.printSorted();
		// 1 in
		// 1 out
		// 2 in
		// 2 out
		// 3 in
		// 3 out
		// 4 in
		// 4 out
		// 5 in
		// 5 out
		// Time order in the slides: 1, 3, 2 in; 2, 1 out; 4, 5 in; 3, 4, 5 out.
	}
}

/* Expected output:
1 in
1 out
2 in
2 out
3 in
3 out
4 in
4 out
5 in
5 out
*/
