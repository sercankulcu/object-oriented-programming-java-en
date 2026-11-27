package inheritance;

// Fragile base class: CountingList counts twice because it does not know
// that addAll of the superclass calls add(). Solution with composition (forwarding): CountingList2.
public class FragileBaseClass {

	static class MyList {
		private String[] items = new String[10];
		private int size;
		void add(String s) { items[size++] = s; }
		void addAll(String[] arr) {
			for (String s : arr) add(s);
		}
		int size() { return size; }
		String item(int i) { return items[i]; }
	}

	static class CountingList extends MyList {
		int addCount = 0;
		@Override void add(String s) {
			addCount++;
			super.add(s);
		}
		@Override void addAll(String[] arr) {
			addCount += arr.length;
			super.addAll(arr);
		}
	}

	// Solution with composition: forwarding
	static class CountingList2 {
		private final MyList list = new MyList(); // has-a
		private int addCount = 0;
		void add(String s) {
			addCount++;
			list.add(s);            // forwards
		}
		void addAll(String[] arr) {
			addCount += arr.length;
			list.addAll(arr);       // forwards
		}
		int getAddCount() { return addCount; }
		int size() { return list.size(); }
	}

	public static void main(String[] args) {
		CountingList l = new CountingList();
		l.addAll(new String[] {"a", "b", "c"});
		System.out.println(l.addCount + " " + l.size());   // 6 3

		CountingList2 l2 = new CountingList2();
		l2.addAll(new String[] {"a", "b", "c"});
		System.out.println(l2.getAddCount()
			+ " " + l2.size());                            // 3 3
		l2.add("d");
		System.out.println(l2.getAddCount() + " " + l2.size());   // 4 4
	}
}

/* Expected output:
6 3
3 3
4 4
*/
