// Producer-consumer: a bounded queue with wait/notifyAll. The producer waits if the queue is full, the consumer
// if it is empty. It also shows why busy waiting (an empty loop) is bad.
public class ProducerConsumer {

	static class BlockingQueue {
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
		public synchronized int getSize() {
			return count;
		}
		public synchronized void add(Object item)
				throws InterruptedException {
			while (count == data.length) {
				wait();
			}
			data[tail] = item;
			tail = (tail + 1) % data.length;
			count++;
			notifyAll();
		}
		public synchronized Object remove()
				throws InterruptedException {
			while (count == 0) {
				wait();
			}
			Object item = data[head];
			data[head] = null;
			head = (head + 1) % data.length;
			count--;
			notifyAll();
			return item;
		}
	}

	// Condition synchronization: a simple queue for the busy waiting example
	static class BusyQueue {
		private int items = 0;
		synchronized boolean isEmpty() { return items == 0; }
		synchronized void add() { items++; }
	}

	static void busyWait(BusyQueue queue) {
		while (queue.isEmpty()) {
			// burns CPU for nothing; if the lock is held
			// the producer can never add
		}
	}

	public static void main(String[] args) throws InterruptedException {
		BusyQueue bq = new BusyQueue();
		bq.add();
		busyWait(bq);   // the queue is not empty: returns at once
		System.out.println("busy waiting finished");   // busy waiting finished

		Output.capture();   // the lines of the producer and the consumer interleave: they are printed sorted
		BlockingQueue queue = new BlockingQueue(2);
		Thread producer = new Thread(() -> {
			try {
				for (int i = 1; i <= 4; i++) {
					queue.add(i);
					System.out.println("produced: " + i);
				}
			} catch (InterruptedException e) { }
		});
		Thread consumer = new Thread(() -> {
			try {
				for (int i = 1; i <= 4; i++) {
					Thread.sleep(100);
					Object x = queue.remove();
					System.out.println("consumed: " + x);
				}
			} catch (InterruptedException e) { }
		});
		producer.start();
		consumer.start();
		producer.join();
		consumer.join();
		Output.printSorted();
		System.out.println("left: " + queue.getSize());
		// consumed: 1
		// consumed: 2
		// consumed: 3
		// consumed: 4
		// produced: 1
		// produced: 2
		// produced: 3
		// produced: 4
		// left: 0
		// Time order in the slides: produced 1, produced 2, produced 3, consumed 1, produced 4,
		// consumed 2, consumed 3, consumed 4 (depends on timing; printed sorted here).
	}
}

/* Expected output:
busy waiting finished
consumed: 1
consumed: 2
consumed: 3
consumed: 4
produced: 1
produced: 2
produced: 3
produced: 4
left: 0
*/
