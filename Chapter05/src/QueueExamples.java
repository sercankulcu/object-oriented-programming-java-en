import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

// Queues: Queue (FIFO), PriorityQueue (natural order, Comparable,
// reverse order) and ArrayDeque (double-ended queue / stack).
public class QueueExamples {

	// Defining the Priority
	static class Task implements Comparable<Task> {
		String name;
		int priority;          // smaller = more urgent

		Task(String name, int priority) {
			this.name = name;
			this.priority = priority;
		}

		@Override
		public int compareTo(Task other) {
			return Integer.compare(priority, other.priority);
		}

		@Override
		public String toString() {
			return name + "(" + priority + ")";
		}
	}

	// Queue: Code Trace
	static void queueTrace() {
		Queue<String> queue = new LinkedList<>();
		queue.offer("Ali");
		queue.offer("Banu");
		queue.offer("Cem");
		System.out.println(queue);          // [Ali, Banu, Cem]
		System.out.println(queue.peek());   // Ali
		System.out.println(queue.poll());   // Ali
		System.out.println(queue.poll());   // Banu
		System.out.println(queue.size());   // 1
		System.out.println(queue.poll());   // Cem
		System.out.println(queue.poll());   // null
	}

	// PriorityQueue Example and PriorityQueue: Code Trace (the same code)
	static void priorityQueueExample() {
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		pq.add(30);
		pq.add(10);
		pq.add(40);
		pq.add(20);
		System.out.println(pq.peek());   // 10 (smallest)
		System.out.println(pq);          // [10, 20, 40, 30] (internal order: heap)
		while (!pq.isEmpty()) {
			System.out.print(pq.poll() + " ");
		}
		System.out.println();            // 10 20 30 40
	}

	// Defining the Priority
	static void definingPriority() {
		PriorityQueue<Task> tasks =
				new PriorityQueue<>();
		tasks.add(new Task("Report", 3));
		tasks.add(new Task("Outage", 1));
		tasks.add(new Task("Meeting", 2));
		while (!tasks.isEmpty()) {
			System.out.println(tasks.poll());   // Outage(1)  Meeting(2)  Report(3)
		}

		PriorityQueue<Integer> maxFirst =
				new PriorityQueue<>(
				Collections.reverseOrder());
		maxFirst.add(30);
		maxFirst.add(10);
		maxFirst.add(40);
		System.out.println(maxFirst.poll());   // 40
	}

	// The ArrayDeque Class
	static void arrayDequeClass() {
		Deque<String> stack = new ArrayDeque<>();
		stack.push("A");     // adds at the front
		stack.push("B");
		System.out.println(stack.pop());   // B
	}

	// ArrayDeque: Code Trace
	static void arrayDequeTrace() {
		ArrayDeque<Integer> numbers = new ArrayDeque<>();
		numbers.addFirst(5);
		numbers.addLast(10);
		numbers.addFirst(1);
		System.out.println(numbers);                   // [1, 5, 10]
		int firstNum = numbers.pollFirst();
		int lastNum = numbers.pollLast();
		System.out.println(firstNum + " " + lastNum);  // 1 10
		System.out.println(numbers.peekFirst());       // 5
	}

	public static void main(String[] args) {
		queueTrace();
		priorityQueueExample();
		definingPriority();
		arrayDequeClass();
		arrayDequeTrace();
	}
}

/* Expected output:
[Ali, Banu, Cem]
Ali
Ali
Banu
1
Cem
null
10
[10, 20, 40, 30]
10 20 30 40
Outage(1)
Meeting(2)
Report(3)
40
B
[1, 5, 10]
1 10
5
*/
