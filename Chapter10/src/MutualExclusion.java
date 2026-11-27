import java.util.Arrays;

// Mutual exclusion: all methods of the priority queue are synchronized; only one thread
// can change the queue at a time. Adding to a full queue throws an exception.
public class MutualExclusion {

	static class HeapFullException extends RuntimeException {
		private static final long serialVersionUID = 1L;
		HeapFullException() { super("Queue full"); }
	}

	static class MinQueue {
		private int[] data;
		private int size;
		public MinQueue(int n) { data = new int[n]; }
		public synchronized void add(int o) {
			if (size == data.length)
				throw new HeapFullException();
			data[size++] = o;
		}
		public synchronized int remove() {   // the smallest
			int min = 0;
			for (int i = 1; i < size; i++) {
				if (data[i] < data[min]) min = i;
			}
			int result = data[min];
			data[min] = data[--size];
			return result;
		}
		public synchronized String toString() {
			return Arrays.toString(Arrays.copyOf(data, size));
		}
	}

	public static void main(String[] args) {
		MinQueue q =
				new MinQueue(3);
		q.add(5);
		q.add(2);
		q.add(8);
		System.out.println(q);         // [5, 2, 8]
		int x = q.remove();
		System.out.println(x);         // 2
		System.out.println(q);         // [5, 8]
		q.add(1);
		try {
			q.add(9);
		} catch (HeapFullException e) {
			String m = e.getMessage();
			System.out.println(m);     // Queue full
		}
	}
}

/* Expected output:
[5, 2, 8]
2
[5, 8]
Queue full
*/
