package objectsclasses;

// Sample problem 1: a static field is shared by all objects, an
// instance field is separate in each object.
public class Problem1 {

	static class Counter {
		static int total = 0;
		int count = 0;
		void inc() { total++; count++; }
	}

	public static void main(String[] args) {
		Counter a = new Counter(), b = new Counter();
		a.inc(); a.inc(); b.inc();
		System.out.print(a.count + " " + b.count);
		System.out.println(" " + Counter.total);   // 2 1 3
	}
}

/* Expected output:
2 1 3
*/
