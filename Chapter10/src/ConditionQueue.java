import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// The Condition interface: a bounded queue written with a Lock and two conditions (notFull, notEmpty);
// await/signal take the place of wait/notify.
public class ConditionQueue {

	static class BlockingQueue {
		private final Lock lock = new ReentrantLock();
		private final Condition notFull =
				lock.newCondition();
		private final Condition notEmpty =
				lock.newCondition();
		private Object[] data;
		private int head = 0;
		private int tail = 0;
		private int count = 0;
		public BlockingQueue(int size) {
			if (size <= 0)
				throw new IllegalArgumentException(
						"capacity must be > 0");
			data = new Object[size];
		}

		public void add(Object item)
				throws InterruptedException {
			lock.lock();
			try {
				while (count == data.length)
					notFull.await();
				data[tail] = item;
				tail = (tail + 1) % data.length;
				count++;
				notEmpty.signal();
			} finally {
				lock.unlock();
			}
		}

		public Object remove()
				throws InterruptedException {
			lock.lock();
			try {
				while (count == 0)
					notEmpty.await();
				Object item = data[head];
				data[head] = null;
				head = (head + 1) % data.length;
				count--;
				notFull.signal();
				return item;
			} finally {
				lock.unlock();
			}
		}
	}

	public static void main(String[] args) throws InterruptedException {
		BlockingQueue queue = new BlockingQueue(2);
		Thread producer = new Thread(() -> {
			try {
				for (int i = 1; i <= 4; i++) queue.add(i);
			} catch (InterruptedException e) { }
		});
		producer.start();
		for (int i = 1; i <= 4; i++) {
			System.out.print(queue.remove() + " ");
		}
		System.out.println();   // 1 2 3 4
		producer.join();
	}
}

/* Expected output:
1 2 3 4
*/
