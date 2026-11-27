import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

// The ready-made solution: java.util.concurrent.ArrayBlockingQueue; put() waits if it is full, take() waits if it is empty.
public class ReadyMadeQueue {
	public static void main(String[] args) throws InterruptedException {
		BlockingQueue<Integer> queue =
				new ArrayBlockingQueue<>(2);
		Thread producer = new Thread(() -> {
			try {
				// put(): waits if the queue is full
				for (int i = 1; i <= 4; i++) queue.put(i);
			} catch (InterruptedException e) { }
		});
		producer.start();
		for (int i = 1; i <= 4; i++) {
			// take(): waits if the queue is empty
			System.out.print(queue.take() + " ");
		}
		System.out.println();   // 1 2 3 4
		producer.join();
	}
}

/* Expected output:
1 2 3 4
*/
